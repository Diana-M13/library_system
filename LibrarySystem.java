package library_system;


import java.util.Collections;
import java.util.LinkedList;
import java.util.Scanner;


//    Task 5 – Library Book Borrowing System
//Scenario:
//You’re writing a small library system where users can borrow books.
//Requirements:
//Custom Exceptions
//BookNotAvailableException → Checked, thrown if the book is already borrowed.
//InvalidUserException → Checked, thrown if the user ID is negative.
//Methods
//borrowBook(int userId, String bookName)
//Throws InvalidUserException if userId < 0.
//Throws BookNotAvailableException if bookName is in the borrowedBooks list.
//Prints "Book borrowed successfully" if all is okay.
//returnBook(String bookName)
//Prints "Book returned successfully".
//No exceptions here.
//Nested Try-Catch in main
//Ask user for user ID and book name.
//Try to borrow the book:
//Catch InvalidUserException → "Invalid user ID"
//Catch BookNotAvailableException → "Book is already borrowed"
//Finally → Print "Thank you for visiting the library"
//Simulate a few borrowed books
//For example, "Harry Potter" and "The Hobbit" are already borrowed.
//Example behavior:
//Input: userId = -1, bookName = "The Hobbit" →
//"Invalid user ID"
//Input: userId = 2, bookName = "Harry Potter" →
//"Book is already borrowed"
//Input: userId = 3, bookName = "1984" →
//"Book borrowed successfully"


public class LibrarySystem {


    static LinkedList<String> availableBooks = new LinkedList<>();
    static LinkedList<String> borrowedBooks = new LinkedList<>();

    static {
        Collections.addAll(availableBooks, "THE LORD OF THE RING", "IF I STAY", "THE GREAT GATSBY", "WHERE THE CRAWDADS SIGN");
        Collections.addAll(borrowedBooks, "HARRY POTTER", "THINKING FAST AND SLOW", "THE COURAGE TO BE DISLIKED", "WHITE NIGHTS");

        availableBooks.removeAll(borrowedBooks);
    }


    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        System.out.print("Hello.Do you want to" +
                " 1.borrow a book \n 2. Return a book \n 3.Exit");
        int userAction = scanner.nextInt();

        if (userAction==1) {

            System.out.print("Input your user ID ");
            int userId = scanner.nextInt();
            System.out.print("Input Book title ");
            scanner.nextLine();
            String bookTitle = scanner.nextLine().toUpperCase();

            try {
                borrowBook(userId, bookTitle);
            } catch (BookNotAvailableException bnae) {
                System.out.println(bnae.getMessage());
            } catch (InvalidUserException iue) {
                System.out.println(iue.getMessage());
            } finally {
                System.out.println("Thank you for visiting our library");
            }
        } else if (userAction==2) {
            System.out.print(" Please input Book title ");
            String bookName = scanner.nextLine().toUpperCase();
            returnBook(bookName);
            System.out.println("Thank You.Have a nice day ");
        } else if (userAction==3){
            System.out.println("You are existing the library");
        } else {
            System.out.println("Please choice 1,2 or 3");
        }
    }


    static void borrowBook(int userId, String bookName) throws InvalidUserException, BookNotAvailableException {


        if (userId < 0) {
            throw new InvalidUserException("Invalid user ID");
        }
        if (!availableBooks.contains(bookName)) {
            if (borrowedBooks.contains(bookName)) {
                throw new BookNotAvailableException("Book is not available at this moment ");

            } else {
                throw new BookNotAvailableException("This book does not belong to this library");

            }


        } else {
            availableBooks.remove(bookName);
            borrowedBooks.add(bookName);
            System.out.println("Book borrowed by " + userId + " successfully 😋");
        }


    }

    static void returnBook(String bookName) {
        if (borrowedBooks.contains(bookName)) {
            borrowedBooks.remove(bookName);
            availableBooks.add(bookName);
        } else System.out.println("This book does not belong to this library");
    }
}
