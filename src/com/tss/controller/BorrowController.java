package com.tss.controller;

import com.tss.exception.MemberAlreadyBorrowedThisBookException;
import com.tss.exception.NoBookBorrowedByMemberException;
import com.tss.exception.NoBookCopyExistsException;
import com.tss.exception.NoMemberExistsException;
import com.tss.model.BookCopy;
import com.tss.model.Borrow;
import com.tss.model.LibraryManagementSystem;
import com.tss.model.Member;

import java.util.HashMap;

import static com.tss.util.Input.takeLong;
import static com.tss.util.Print.*;

public class BorrowController {
    private final LibraryManagementSystem lms;
    private final Selectors selector;
    public BorrowController(LibraryManagementSystem lms){
        this.lms = lms;
        selector = new Selectors(lms);
    }

    public void addNewBorrow(){
        if(!lms.memberService.isThereAnyMember()){
            throw new NoMemberExistsException();
        }
        if(!lms.bookCopyService.isThereAnyBookCopy()){
            throw new NoBookCopyExistsException();
        }

        Member selectedMember = selector.selectMember();
        BookCopy selectedBookCopy = selector.selectBookCopy();

        if(lms.borrowService.isBookTemplateDuplicate(selectedMember, selectedBookCopy)){
            throw new MemberAlreadyBorrowedThisBookException();
        }

        lms.borrowService.addNewBorrow(selectedMember, selectedBookCopy);
        success("Book successfully borrowed.");
    }

    public void getBooksBorrowedByMember(){
        if(!lms.memberService.isThereAnyMember()){
            throw new NoMemberExistsException();
        }

        Member selectedMember = selector.selectMember();
        HashMap<Long, Borrow> map = lms.borrowService.getBorrowedBooks(selectedMember);
        if(map == null){
            failure("No Books Borrowed.");
            return;
        }
        for(Borrow b: map.values()){
            success(b.bookBorrowed.toString());
        }
    }

    public void returnBook(){
        if(!lms.memberService.isThereAnyMember()){
            throw new NoMemberExistsException();
        }
        if(!lms.bookCopyService.isThereAnyBookCopy()){
            throw new NoBookCopyExistsException();
        }

        Member selectedMember = selector.selectMember();
        HashMap<Long, Borrow> borrowedBooks = lms.borrowService.getBorrowedBooks(selectedMember);

        if(borrowedBooks == null || borrowedBooks.isEmpty()){
            throw new NoBookBorrowedByMemberException();
        }
        while(true) {
            info("Enter Book ISBN: ");
            long isbn = takeLong();

            if(borrowedBooks.containsKey(isbn)){
                lms.borrowService.returnBook(borrowedBooks.get(isbn));
                break;
            }
            failure("No book is borrowed with this ISBN.");
        }

        success("Book successfully returned.");
    }
}
