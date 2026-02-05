package com.tss.exception;

public class RedundantIsbnNumberException extends RuntimeException{
    public RedundantIsbnNumberException(){
        super("Book Template with this ISBN already Exists.");
    }
}
