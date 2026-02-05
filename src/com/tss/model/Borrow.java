package com.tss.model;

import static com.tss.model.LibraryManagementSystem.newId;

public class Borrow {
    public final int id;
    public final Member borrower;
    public final BookCopy bookBorrowed;

    public Borrow(Member borrower, BookCopy bookBorrowed) {
        this.id = newId++;
        this.borrower = borrower;
        this.bookBorrowed = bookBorrowed;
    }

}
