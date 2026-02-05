package com.tss.exception;

public class NoBookCopyExistsException extends RuntimeException{
    public NoBookCopyExistsException(){
        super("Not a single book exists.");
    }
}
