package com.tss.repository;

import com.tss.model.BookTemplate;

public interface BookTemplateRepository {
    void addNewBookTemplate(BookTemplate bt);
    BookTemplate getBookTemplateByISBN(long isbn);
}
