package com.tss.service;

import com.tss.model.BookTemplate;
import com.tss.repository.BookCopyRepository;
import com.tss.model.BookCopy;

import java.util.List;

public class BookCopyService {
    private final BookCopyRepository bookCopyRepo;

    public BookCopyService(BookCopyRepository bookCopyRepo){
        this.bookCopyRepo = bookCopyRepo;
    }

    public int addNewBookCopy(BookTemplate bookTemplate){
        BookCopy book = new BookCopy(bookTemplate);
        bookCopyRepo.addNewBookCopy(book);
        return book.id;
    }

    public boolean isThereAnyBookCopy(){
        return bookCopyRepo.isThereAnyBookCopy();
    }

    public BookCopy getBookCopyById(int id){
        return bookCopyRepo.getBookCopyById(id);
    }

    public List<BookCopy> getAllBooks(){
        return bookCopyRepo.getAllBooks();
    }
}
