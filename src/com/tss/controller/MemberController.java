package com.tss.controller;

import com.tss.exception.NoMemberExistsException;
import com.tss.model.LibraryManagementSystem;
import com.tss.model.Member;

import static com.tss.util.Input.takeString;
import static com.tss.util.Print.*;

public class MemberController {
    private final LibraryManagementSystem lms;
    public MemberController(LibraryManagementSystem lms){
        this.lms = lms;
    }

    public void addNewMember() {
        info("Enter Name: ");
        String name = takeString();

        String email;
        while(true){
            info("Enter Email: ");
            email = takeString();

            if(lms.memberService.doesEmailExist(email)){
                failure("A member with this email already exists.");
                continue;
            }
            break;
        }

        int memberId = lms.memberService.addNewMember(name, email);
        success("New Member's Id: " + memberId);
    }

    public void viewAllMembers(){
        if(!lms.memberService.isThereAnyMember()){
            throw new NoMemberExistsException();
        }
        info("Members List: ");
        for(Member m: lms.memberService.getAllMembers()){
            success(m.toString());
        }

    }
}
