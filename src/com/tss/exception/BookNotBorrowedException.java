package com.tss.exception;

public class BookNotBorrowedException extends RuntimeException{
    public BookNotBorrowedException(){
        super("This Book is not borrowed right now.");
    }
}
