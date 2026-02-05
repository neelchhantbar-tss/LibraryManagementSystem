package com.tss.exception;

public class NoMemberExistsException extends RuntimeException{
    public NoMemberExistsException(){
        super("Not a single Member exists.");
    }
}
