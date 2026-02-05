package com.tss.repository.InMemory;

import com.tss.model.BookCopy;
import com.tss.repository.BookCopyRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class InMemoryBookCopyRepository implements BookCopyRepository {

    private final HashMap<Integer, BookCopy> books;

    public InMemoryBookCopyRepository(){
        books = new HashMap<>();
    }

    @Override
    public void addNewBookCopy(BookCopy book) {
        books.put(book.id, book);
    }

    @Override
    public BookCopy getBookCopyById(int bookCopyId) {
        return books.getOrDefault(bookCopyId,null);
    }

    @Override
    public boolean isThereAnyBookCopy(){
        return !books.isEmpty();
    }

    @Override
    public List<BookCopy> getAllBooks(){
        return new ArrayList<>(books.values());
    }
}
