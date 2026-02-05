package com.tss.repository;

import com.tss.model.Borrow;
import com.tss.model.Member;

import java.util.HashMap;

public interface BorrowRepository {
    void addNewBorrow(Member m, Borrow b);
    HashMap<Long, Borrow> getBorrowedBooksByMemberId(int id);
    void returnBook(Borrow b);
}
