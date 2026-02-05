package com.tss.model;

import com.tss.repository.BookCopyRepository;
import com.tss.repository.BookTemplateRepository;
import com.tss.repository.BorrowRepository;
import com.tss.repository.MemberRepository;
import com.tss.service.BookCopyService;
import com.tss.service.BookTemplateService;
import com.tss.service.BorrowService;
import com.tss.service.MemberService;

public class LibraryManagementSystem {
    public static int newId = 0;

    public final BookTemplateService bookTemplateService;
    public final BookCopyService bookCopyService;
    public final MemberService memberService;
    public final BorrowService borrowService;

    public LibraryManagementSystem(BookTemplateRepository bookTemplateRepo, BookCopyRepository bookCopyRepo, MemberRepository memberRepo, BorrowRepository borrowRepo) {
        bookTemplateService = new BookTemplateService(bookTemplateRepo);
        bookCopyService = new BookCopyService(bookCopyRepo);
        memberService = new MemberService(memberRepo);
        borrowService = new BorrowService(borrowRepo);
    }
}
