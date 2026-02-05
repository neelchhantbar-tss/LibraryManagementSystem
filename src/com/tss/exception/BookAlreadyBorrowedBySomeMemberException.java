package com.tss.exception;

public class BookAlreadyBorrowedBySomeMemberException extends RuntimeException {
    public BookAlreadyBorrowedBySomeMemberException(){
        super("This Book is already borrowed by someone.");
    }
}
