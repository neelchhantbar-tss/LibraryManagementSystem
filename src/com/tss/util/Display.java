package com.tss.util;

import static com.tss.util.Print.info;

public class Display {
    public static void displayMainMenu(){
        info("""
                1. Add New Book
                2. Add Library Member
                3. Borrow a Book
                4. View All Books
                5. View All Members
                6. View Books Borrowed by a Member
                7. Check Which member borrowed a particular book
                8. Return Book
                0. Exit
                Enter:""");
    }
}
