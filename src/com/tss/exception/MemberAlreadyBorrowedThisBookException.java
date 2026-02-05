package com.tss.exception;

public class MemberAlreadyBorrowedThisBookException extends RuntimeException {
    public MemberAlreadyBorrowedThisBookException(){
        super("This Member has already borrowed a copy of this same book.");
    }
}
