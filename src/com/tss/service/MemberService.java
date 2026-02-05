package com.tss.service;

import com.tss.model.Member;
import com.tss.repository.MemberRepository;

import java.util.List;

public class MemberService {

    private final MemberRepository memberRepo;

    public MemberService(MemberRepository memberRepo){
        this.memberRepo = memberRepo;
    }

    public int addNewMember(String name, String email){
        if(memberRepo.doesEmailExist(email)){
            throw new IllegalArgumentException("A Member with this Email already exists.");
        }
        Member member = new Member(name, email);
        memberRepo.addNewMember(member);
        return member.id;
    }

    public boolean doesEmailExist(String email){
        return memberRepo.doesEmailExist(email);
    }

    public boolean isThereAnyMember(){
        return memberRepo.isThereAnyMember();
    }

    public Member getMemberById(int id){
        return memberRepo.getMemberById(id);
    }

    public List<Member> getAllMembers(){
        return memberRepo.getAllMembers();
    }
}
