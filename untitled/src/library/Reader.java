package library;

public class Reader {
    private String name;
    private int age;
    private int borrowedBooks;

    public Reader() {
        this("Unknown", 18, 0);
    }

    public Reader(String name, int age,
                  int borrowedBooks) {
        this.name = name;
        setAge(age);
        setBorrowedBooks(borrowedBooks);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    public int getBorrowedBooks() {
        return borrowedBooks;
    }

    public void setBorrowedBooks(int borrowedBooks) {
        if (borrowedBooks >= 0 && borrowedBooks <= 5) {
            this.borrowedBooks = borrowedBooks;
        } else {
            System.out.println("Invalid book count!");
        }
    }

    public int remainingLimit() {
        return 5 - borrowedBooks;
    }

    public void takeBook() {
        if (borrowedBooks < 5) {
            this.borrowedBooks++;
            System.out.println(name + " took a book.");
        } else {
            System.out.println("Book limit reached.");
        }
    }
}