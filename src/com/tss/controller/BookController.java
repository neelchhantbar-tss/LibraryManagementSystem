package com.tss.controller;

import com.tss.datatype.BookCategory;
import com.tss.exception.NoBookCopyExistsException;
import com.tss.model.BookCopy;
import com.tss.model.BookTemplate;
import com.tss.model.LibraryManagementSystem;
import com.tss.model.Member;

import static com.tss.util.Input.takeLong;
import static com.tss.util.Input.takeString;
import static com.tss.util.Print.*;

public class BookController {
    private final LibraryManagementSystem lms;
    private final Selectors selector;
    public BookController(LibraryManagementSystem lms){
        this.lms = lms;
        selector = new Selectors(lms);
    }

    public void addNewBook() {
        info("Enter Book's ISBN Number: ");
        long isbn = takeLong();

        BookTemplate template = lms.bookTemplateService.getBookTemplateByISBN(isbn);
        int id;
        if(template != null){
            id = lms.bookCopyService.addNewBookCopy(template);
            success("Remaining Details fetched from past entry of this book.");
            success("New Book's Id: " + id);
            return;
        }

        info("Enter Book's Name: ");
        String name = takeString();

        info("Enter Author's Name: ");
        String author = takeString();

        BookCategory category;
        while (true) {
            info("Available Book Category: ");
            for(BookCategory c: BookCategory.values()){
                info(c.toString());
            }
            info("Enter Book Category: ");
            String input = takeString().trim().toUpperCase();

            try {
                category = BookCategory.valueOf(input);
                break;
            } catch (IllegalArgumentException e) {
                failure("Invalid Choice !");
            }
        }

        lms.bookTemplateService.addNewBookTemplate(isbn, name, author, category);
        BookTemplate bookTemplate = lms.bookTemplateService.getBookTemplateByISBN(isbn);
        id = lms.bookCopyService.addNewBookCopy(bookTemplate);
        success("New Book's Id: " + id);
    }

    public void viewAllBooks(){
        if(!lms.bookCopyService.isThereAnyBookCopy()){
            throw new NoBookCopyExistsException();
        }
        info("Books List: ");
        for(BookCopy b: lms.bookCopyService.getAllBooks()){
            success(b.toString());
        }
    }

    public void getBookBorrower(){
        if(!lms.bookCopyService.isThereAnyBookCopy()){
            throw new NoBookCopyExistsException();
        }
        BookCopy selectedBook = selector.selectBookCopy();
        Member member = selectedBook.getBorrower();
        success(member.toString());
    }
}
