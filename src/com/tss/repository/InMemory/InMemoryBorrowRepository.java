package com.tss.repository.InMemory;

import com.tss.model.BookCopy;
import com.tss.model.Borrow;
import com.tss.model.Member;
import com.tss.repository.BorrowRepository;

import java.util.HashMap;

public class InMemoryBorrowRepository implements BorrowRepository {

    private final HashMap<Integer, HashMap<Long, Borrow>> allMemberBorrowRecord;

    public InMemoryBorrowRepository(){
        allMemberBorrowRecord = new HashMap<>();
    }

    @Override
    public void addNewBorrow(Member member, Borrow borrow) {
        HashMap<Long, Borrow> value = allMemberBorrowRecord.getOrDefault(member.id, new HashMap<>());
        value.put(borrow.bookBorrowed.template.isbn(), borrow);
        allMemberBorrowRecord.put(member.id, value);
    }

    @Override
    public HashMap<Long, Borrow> getBorrowedBooksByMemberId(int memberId) {
        return allMemberBorrowRecord.getOrDefault(memberId, null);
    }

    @Override
    public void returnBook(Borrow borrow){
        Member member = borrow.borrower;
        BookCopy bookCopy = borrow.bookBorrowed;
        HashMap<Long, Borrow> map = allMemberBorrowRecord.get(member.id);
        map.remove(bookCopy.template.isbn());
    }
}
