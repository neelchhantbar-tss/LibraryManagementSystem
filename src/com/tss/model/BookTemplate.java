package com.tss.model;

import com.tss.datatype.BookCategory;

public record BookTemplate(long isbn, String title, String author, BookCategory category) {

    @Override
    public String toString() {
        return "BookTemplate{" +
                "isbn=" + isbn +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category=" + category +
                '}';
    }
}


