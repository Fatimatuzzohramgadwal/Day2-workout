class Book {
    private String title;
    private String author;
    private double price;

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void printDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("-------------------------");
    }
}

public class Books{
    public static void main(String[] args) {
        Book b1 = new Book("The Alchemist", "Paulo Coelho", 399.50);
        Book b2 = new Book("Clean Code", "Robert C. Martin", 599.00);

        b1.printDetails();
        b2.printDetails();
    }
}