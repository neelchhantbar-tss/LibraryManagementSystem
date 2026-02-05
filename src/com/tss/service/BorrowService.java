package com.tss.service;

import com.tss.exception.MemberAlreadyBorrowedThisBookException;
import com.tss.model.BookCopy;
import com.tss.model.Borrow;
import com.tss.model.Member;
import com.tss.repository.BorrowRepository;

import java.util.HashMap;

public class BorrowService {

    private final BorrowRepository borrowRepo;

    public BorrowService(BorrowRepository borrowRepo){
        this.borrowRepo = borrowRepo;
    }

    public boolean isBookTemplateDuplicate(Member member, BookCopy book){
        HashMap<Long, Borrow> borrowedBooks = getBorrowedBooks(member);
        if(borrowedBooks == null){
            return false;
        }
        return (borrowedBooks.containsKey(book.template.isbn()));
    }

    public void addNewBorrow(Member member, BookCopy book){
        if(isBookTemplateDuplicate(member, book))
            throw new MemberAlreadyBorrowedThisBookException();
        borrowRepo.addNewBorrow(member, new Borrow(member, book));
        book.borrow(member);
    }

    public HashMap<Long, Borrow> getBorrowedBooks(Member member){
        return borrowRepo.getBorrowedBooksByMemberId(member.id);
    }

    public void returnBook(Borrow borrow){
        borrow.bookBorrowed.returnBook();
        borrowRepo.returnBook(borrow);
    }
}
