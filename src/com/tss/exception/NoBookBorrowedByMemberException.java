package com.tss.exception;

public class NoBookBorrowedByMemberException extends RuntimeException{
    public NoBookBorrowedByMemberException(){
        super("This member has no current record of borrowing any book.");
    }
}
