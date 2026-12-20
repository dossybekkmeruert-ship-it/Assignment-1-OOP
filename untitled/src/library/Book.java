package library;

public class Book {
    private String title;
    private double price;
    private boolean available;

    private static int totalBooks = 0;

    public Book() {
        this("Unknown", 0, true);
    }

    public Book(String title, double price,
                boolean available) {
        this.title = title;
        setPrice(price);
        this.available = available;
        totalBooks++;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price!");
        }
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public double calculateDiscountPrice() {
        return price * 0.9;
    }

    public void borrowBook() {
        if (available) {
            this.available = false;
            System.out.println(title + " borrowed.");
        } else {
            System.out.println("Book is unavailable.");
        }
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}
