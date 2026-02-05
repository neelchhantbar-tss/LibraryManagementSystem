import com.tss.controller.BookController;
import com.tss.controller.BorrowController;
import com.tss.controller.MemberController;
import com.tss.model.LibraryManagementSystem;

import com.tss.repository.InMemory.InMemoryBookCopyRepository;
import com.tss.repository.InMemory.InMemoryBookTemplateRepository;
import com.tss.repository.InMemory.InMemoryBorrowRepository;
import com.tss.repository.InMemory.InMemoryMemberRepository;

import static com.tss.util.Display.displayMainMenu;
import static com.tss.util.Input.takeInt;
import static com.tss.util.Print.exception;
import static com.tss.util.Print.failure;
import static java.lang.System.exit;

public class Main {
    public static void main(String[] args) {

        LibraryManagementSystem lms =
                new LibraryManagementSystem(new InMemoryBookTemplateRepository(),
                                            new InMemoryBookCopyRepository(),
                                            new InMemoryMemberRepository(),
                                            new InMemoryBorrowRepository());

        BookController bookController =
                new BookController(lms);
        MemberController memberController =
                new MemberController(lms);
        BorrowController borrowController =
                new BorrowController(lms);

        while(true){
            try{
                displayMainMenu();
                int choice = takeInt();
                switch(choice){
                    case 1 -> bookController.addNewBook();
                    case 2 -> memberController.addNewMember();
                    case 3 -> borrowController.addNewBorrow();
                    case 4 -> bookController.viewAllBooks();
                    case 5 -> memberController.viewAllMembers();
                    case 6 -> borrowController.getBooksBorrowedByMember();
                    case 7 -> bookController.getBookBorrower();
                    case 8 -> borrowController.returnBook();
                    case 0 -> exit(0);
                    default -> failure("Invalid choice");
                }
            }
            catch(Exception e){
                exception(e);
            }
        }
    }
}