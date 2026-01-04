import java.util.ArrayList;
import java.util.Scanner;

class Book {
    int id;
    String name;
    boolean isIssued;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.isIssued = false;
    }
}


class Library {
    ArrayList<Book> books = new ArrayList<>();

 
    void addBook(int id, String name) {
        books.add(new Book(id, name));
        System.out.println("Book added successfully.");
    }

    void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\nID\tBook Name\tStatus");
        for (Book b : books) {
            System.out.println(b.id + "\t" + b.name + "\t" +
                    (b.isIssued ? "Issued" : "Available"));
        }
    }

    void issueBook(int id) {
        for (Book b : books) {
            if (b.id == id && !b.isIssued) {
                b.isIssued = true;
                System.out.println("Book issued successfully.");
                return;
            }
        }
        System.out.println("Book not available or already issued.");
    }


    void returnBook(int id) {
        for (Book b : books) {
            if (b.id == id && b.isIssued) {
                b.isIssued = false;
                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid book ID or book not issued.");
    }
}


public class Task_5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\n====== DIGITAL LIBRARY ======");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- ADMIN MENU ---");
                    System.out.println("1. Add Book");
                    System.out.println("2. View Books");
                    System.out.print("Enter choice: ");
                    int adminChoice = sc.nextInt();

                    if (adminChoice == 1) {
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine(); 
                        System.out.print("Enter Book Name: ");
                        String name = sc.nextLine();
                        library.addBook(id, name);
                    } else if (adminChoice == 2) {
                        library.viewBooks();
                    } else {
                        System.out.println("Invalid Admin Choice");
                    }
                    break;

  
                case 2:
                    System.out.println("\n--- USER MENU ---");
                    System.out.println("1. View Books");
                    System.out.println("2. Issue Book");
                    System.out.println("3. Return Book");
                    System.out.print("Enter choice: ");
                    int userChoice = sc.nextInt();

                    if (userChoice == 1) {
                        library.viewBooks();
                    } else if (userChoice == 2) {
                        System.out.print("Enter Book ID to Issue: ");
                        int id = sc.nextInt();
                        library.issueBook(id);
                    } else if (userChoice == 3) {
                        System.out.print("Enter Book ID to Return: ");
                        int id = sc.nextInt();
                        library.returnBook(id);
                    } else {
                        System.out.println("Invalid User Choice");
                    }
                    break;

           
                case 3:
                    System.out.println("Thank you for using Digital Library!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice. Try again.");
            }
        }
    }
}