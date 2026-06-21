public class book {
    private String title;
    private String author;
    private String isbn;
    private double price;

    public book(String title, String author, String isbn, double price) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Book Details:");
        System.out.println("  Title:  " + title);
        System.out.println("  Author: " + author);
        System.out.println("  ISBN:   " + isbn);
        System.out.println("  Price:  $" + price);
    }
}
