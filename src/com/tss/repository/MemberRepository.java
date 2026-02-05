package com.tss.repository;

import com.tss.model.Member;

import java.util.List;

public interface MemberRepository {
    void addNewMember(Member m);
    boolean doesEmailExist(String email);
    boolean isThereAnyMember();
    Member getMemberById(int id);
    List<Member> getAllMembers();
}
