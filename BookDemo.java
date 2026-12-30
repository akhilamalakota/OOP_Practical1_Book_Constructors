class Book {
    private String title;
    private String author;
    private double price;
    private int pages;

    // 1. Default constructor
    public Book() {
        this.title = "Untitled";
        this.author = "Unknown";
        this.price = 0.0;
        this.pages = 0;
        System.out.println("Default constructor called");
    }

    // 2. Parameterised constructor (all fields)
    public Book(String title, String author, double price, int pages) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.pages = pages;
        System.out.println("Parameterised constructor (4 args) called");
    }

    // 3. Overloaded constructor (only title and author)
    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.price = 199.0;
        this.pages = 100;
        System.out.println("Overloaded constructor (2 args) called");
    }

    // 4. Overloaded copy constructor
    public Book(Book other) {
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
        this.pages = other.pages;
        System.out.println("Copy constructor called");
    }

    public void display() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Book{title='" + title + "', author='" + author +
               "', price=" + price + ", pages=" + pages + "}";
    }
}

public class BookDemo {
    public static void main(String[] args) {
        System.out.println("=== Demonstrating all Book constructors ===\n");

        Book b1 = new Book();
        b1.display();

        Book b2 = new Book("Clean Code", "Robert C. Martin", 550.0, 464);
        b2.display();

        Book b3 = new Book("The Alchemist", "Paulo Coelho");
        b3.display();

        Book b4 = new Book(b2);
        b4.display();

        System.out.println("\nTotal objects created: 4");
        System.out.println("b2 == b4 ? " + (b2 == b4) + " (different objects, same data)");
    }
}
