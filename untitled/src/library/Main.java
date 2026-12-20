package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book book1 = new Book("Harry Potter", 5000, true);
        Book book2 = new Book("Java Basics", 7000, true);
        Book book3 = new Book();

        book3.setTitle("The Hobbit");
        book3.setPrice(4500);

        System.out.println("=== BOOKS ===");

        Book[] books = {book1, book2, book3};

        for (Book book : books) {
            System.out.println(
                    book.getTitle() +
                            " | Price: " + book.getPrice() +
                            " | Available: " + book.isAvailable()
            );
        }

        System.out.println("\n=== BOOK METHODS ===");

        System.out.println("Old price: " + book1.getPrice());

        book1.setPrice(6000);

        System.out.println("New price: " + book1.getPrice());

        System.out.println("Discount price: " +
                book1.calculateDiscountPrice());

        System.out.println("Before: " + book1.isAvailable());

        book1.borrowBook();

        System.out.println("After: " + book1.isAvailable());

        System.out.println("\n=== READER ===");

        System.out.print("Enter reader name: ");
        String name = scanner.nextLine();

        System.out.print("Enter reader age: ");
        int age = scanner.nextInt();

        Reader reader = new Reader(name, age, 0);

        System.out.println("Name: " + reader.getName());
        System.out.println("Age: " + reader.getAge());

        System.out.println("Books before: " +
                reader.getBorrowedBooks());

        reader.takeBook();

        System.out.println("Books after: " +
                reader.getBorrowedBooks());

        System.out.println("Remaining limit: " +
                reader.remainingLimit());

        System.out.println("\n=== LIBRARIAN ===");

        Librarian librarian =
                new Librarian("Aruzhan", 300000, 3);

        System.out.println("Name: " + librarian.getName());

        System.out.println("Experience: " +
                librarian.getExperience());

        System.out.println("Old salary: " +
                librarian.getSalary());

        librarian.increaseSalary(10);

        System.out.println("New salary: " +
                librarian.getSalary());

        System.out.println("Annual salary: " +
                librarian.calculateAnnualSalary());

        System.out.println("\n=== STATIC METHOD ===");

        System.out.println("Total books: " +
                Book.getTotalBooks());

        scanner.close();
    }
}
