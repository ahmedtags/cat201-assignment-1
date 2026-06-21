public class Main {
    public static void main(String[] args) {
        System.out.println("=== CAT201 Assignment 1: Java OOP Demo ===");
        book myBook = new book("Clean Code", "Robert C. Martin", "978-0132350884", 42.99);
        myBook.displayDetails();
        
        System.out.println("\nUpdating price of the book using setter...");
        myBook.setPrice(39.99);
        myBook.displayDetails();
        System.out.println("===========================================");
    }
}
