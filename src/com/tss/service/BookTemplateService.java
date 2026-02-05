package com.tss.service;

import com.tss.datatype.BookCategory;
import com.tss.exception.RedundantIsbnNumberException;
import com.tss.model.BookTemplate;
import com.tss.repository.BookTemplateRepository;

public class BookTemplateService {
    private final BookTemplateRepository bookTemplateRepo;

    public BookTemplateService(BookTemplateRepository bookTemplateRepo){
        this.bookTemplateRepo = bookTemplateRepo;
    }

    public void addNewBookTemplate(long isbn, String title, String author, BookCategory bookCategory){
        if(getBookTemplateByISBN(isbn) != null){
            throw new RedundantIsbnNumberException();
        }
        bookTemplateRepo.addNewBookTemplate(new BookTemplate(isbn, title, author, bookCategory));
    }

    public BookTemplate getBookTemplateByISBN(long isbn){
        return bookTemplateRepo.getBookTemplateByISBN(isbn);
    }
}
