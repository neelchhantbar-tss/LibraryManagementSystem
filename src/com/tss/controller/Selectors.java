package com.tss.controller;

import com.tss.exception.NoBookCopyExistsException;
import com.tss.exception.NoMemberExistsException;
import com.tss.model.BookCopy;
import com.tss.model.LibraryManagementSystem;
import com.tss.model.Member;

import static com.tss.util.Input.takeInt;
import static com.tss.util.Print.*;

public class Selectors {

    private final LibraryManagementSystem lms;
    public Selectors(LibraryManagementSystem lms){
        this.lms = lms;
    }

    public Member selectMember(){
        if(!lms.memberService.isThereAnyMember()){
            throw new NoMemberExistsException();
        }
        Member selectedMember;
        while(true) {
            try {
                info("Enter Member Id: ");
                int id = takeInt();

                selectedMember = lms.memberService.getMemberById(id);
                if (selectedMember == null) {
                    throw new IllegalArgumentException("Invalid Id.");
                }
                break;
            }
            catch(Exception e){
                exception(e);
            }
        }
        return selectedMember;
    }

    public BookCopy selectBookCopy(){
        if(!lms.bookCopyService.isThereAnyBookCopy()){
            throw new NoBookCopyExistsException();
        }
        BookCopy selectedBook;
        while(true) {
            try {
                info("Enter Book Id: ");
                int id = takeInt();

                selectedBook = lms.bookCopyService.getBookCopyById(id);
                if (selectedBook == null) {
                    throw new IllegalArgumentException("Invalid Id.");
                }
                break;
            }
            catch(Exception e){
                exception(e);
            }
        }
        return selectedBook;
    }
}
