package com.tss.repository.InMemory;

import com.tss.model.BookTemplate;
import com.tss.repository.BookTemplateRepository;

import java.util.HashMap;

public class InMemoryBookTemplateRepository implements BookTemplateRepository {

    private final HashMap<Long, BookTemplate> templates;

    public InMemoryBookTemplateRepository(){
        templates = new HashMap<>();
    }

    @Override
    public void addNewBookTemplate(BookTemplate bookTemplate) {
        templates.put(bookTemplate.isbn(), bookTemplate);
    }

    @Override
    public BookTemplate getBookTemplateByISBN(long isbn) {
        return templates.getOrDefault(isbn,null);
    }
}
