package com.tss.model;

import static com.tss.model.LibraryManagementSystem.newId;

public class Member {
    public final int id;
    public final String name, email;

    public Member(String name, String email) {
        this.id = newId++;
        this.name = name;
        this.email = email;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
