package com.tss.model;

import com.tss.exception.BookAlreadyBorrowedBySomeMemberException;
import com.tss.exception.BookNotBorrowedException;

import static com.tss.model.LibraryManagementSystem.newId;

public class BookCopy {
    public final int id;
    public final BookTemplate template;
    private boolean isBorrowed;
    private Member borrower;

    public BookCopy(BookTemplate template) {
        id = newId++;
        this.template = template;
        this.isBorrowed = false;
        this.borrower = null;
    }

    public boolean getIsBorrowed(){
        return isBorrowed;
    }

    public Member getBorrower(){
        if(!getIsBorrowed()){
            throw new BookNotBorrowedException();
        }
        return borrower;
    }

    public void borrow(Member member){
        if(isBorrowed){
            throw new BookAlreadyBorrowedBySomeMemberException();
        }
        isBorrowed = true;
        borrower = member;
    }

    @Override
    public String toString() {
        return "BookCopy{" +
                "id=" + id +
                ", template=" + template +
                ", isBorrowed=" + isBorrowed +
                ", borrower=" + borrower +
                '}';
    }

    public void returnBook(){
        this.isBorrowed = false;
        borrower = null;
    }
}
