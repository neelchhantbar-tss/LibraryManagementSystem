package com.tss.repository;

import com.tss.model.BookCopy;

import java.util.List;

public interface BookCopyRepository {
    void addNewBookCopy(BookCopy b);
    BookCopy getBookCopyById(int id);
    boolean isThereAnyBookCopy();
    List<BookCopy> getAllBooks();
}
