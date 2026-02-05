package com.tss.repository.InMemory;

import com.tss.model.Member;
import com.tss.repository.MemberRepository;

import java.util.*;

public class InMemoryMemberRepository implements MemberRepository {

    private final HashMap<Integer, Member> members;
    private final Set<String> memberEmails;

    public InMemoryMemberRepository(){
        members = new HashMap<>();
        memberEmails = new HashSet<>();
    }

    @Override
    public void addNewMember(Member member) {
        members.put(member.id, member);
        memberEmails.add(member.email);
    }

    @Override
    public boolean doesEmailExist(String email) {
        return memberEmails.contains(email);
    }

    @Override
    public boolean isThereAnyMember(){
        return !memberEmails.isEmpty();
    }

    @Override
    public Member getMemberById(int id){
        return members.getOrDefault(id, null);
    }

    @Override
    public List<Member> getAllMembers(){
        return new ArrayList<>(members.values());
    }
}
