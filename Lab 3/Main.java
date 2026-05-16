import java.util.InputMismatchException;
import java.util.Scanner;

class Book {

    private int id;
    private String title;
    private String author;
    private String publisher;
    private int year;
    private int pages;
    private double price;

    public Book(int id, String title, String author,
                String publisher, int year,
                int pages, double price) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.year = year;
        this.pages = pages;
        this.price = price;
    }

    public String getAuthor() {
        return author;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getYear() {
        return year;
    }

    public void print() {

        System.out.printf(
                "%-5d %-20s %-15s %-15s %-10d %-10d %-10.2f\n",
                id, title, author, publisher,
                year, pages, price
        );
    }
}

public class Main {

    public static void printHeader() {

        System.out.printf(
                "%-5s %-20s %-15s %-15s %-10s %-10s %-10s\n",
                "ID", "Title", "Author",
                "Publisher", "Year",
                "Pages", "Price"
        );

        System.out.println(
                "-------------------------------------------------------------------------------");
    }

    public static void findByAuthor(Book[] books, String author) {

        boolean found = false;

        printHeader();

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {

                book.print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this author.");
        }
    }

    public static void findByPublisher(Book[] books, String publisher) {

        boolean found = false;

        printHeader();

        for (Book book : books) {

            if (book.getPublisher().equalsIgnoreCase(publisher)) {

                book.print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found for this publisher.");
        }
    }

    public static void findAfterYear(Book[] books, int year) {

        boolean found = false;

        printHeader();

        for (Book book : books) {

            if (book.getYear() > year) {

                book.print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No books found after this year.");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Book[] books = new Book[5];

        System.out.println("Enter information about 5 books:\n");

        for (int i = 0; i < books.length; i++) {

            System.out.println("Book #" + (i + 1));

            int id;
            int year;
            int pages;
            double price;

            while (true) {

                try {

                    System.out.print("Enter ID: ");
                    id = scanner.nextInt();

                    if (id <= 0) {
                        throw new IllegalArgumentException();
                    }

                    break;

                } catch (InputMismatchException e) {

                    System.out.println("Error: ID must be an integer.");
                    scanner.nextLine();

                } catch (IllegalArgumentException e) {

                    System.out.println("Error: ID must be positive.");
                }
            }

            scanner.nextLine();

            System.out.print("Enter title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author: ");
            String author = scanner.nextLine();

            System.out.print("Enter publisher: ");
            String publisher = scanner.nextLine();

            while (true) {

                try {

                    System.out.print("Enter year: ");
                    year = scanner.nextInt();

                    if (year < 1000 || year > 2026) {
                        throw new IllegalArgumentException();
                    }

                    break;

                } catch (InputMismatchException e) {

                    System.out.println("Error: Year must be an integer.");
                    scanner.nextLine();

                } catch (IllegalArgumentException e) {

                    System.out.println("Error: Invalid year.");
                }
            }

            while (true) {

                try {

                    System.out.print("Enter pages: ");
                    pages = scanner.nextInt();

                    if (pages <= 0) {
                        throw new IllegalArgumentException();
                    }

                    break;

                } catch (InputMismatchException e) {

                    System.out.println("Error: Pages must be an integer.");
                    scanner.nextLine();

                } catch (IllegalArgumentException e) {

                    System.out.println("Error: Pages must be positive.");
                }
            }

            while (true) {

                try {

                    System.out.print("Enter price: ");
                    price = scanner.nextDouble();

                    if (price <= 0) {
                        throw new IllegalArgumentException();
                    }

                    break;

                } catch (InputMismatchException e) {

                    System.out.println("Error: Price must be a number.");
                    scanner.nextLine();

                } catch (IllegalArgumentException e) {

                    System.out.println("Error: Price must be positive.");
                }
            }

            scanner.nextLine();

            books[i] = new Book(
                    id,
                    title,
                    author,
                    publisher,
                    year,
                    pages,
                    price
            );

            System.out.println();
        }

        System.out.println("\nALL BOOKS:");

        printHeader();

        for (Book book : books) {
            book.print();
        }

        System.out.print("\nEnter author for search: ");
        String searchAuthor = scanner.nextLine();

        findByAuthor(books, searchAuthor);

        System.out.print("\nEnter publisher for search: ");
        String searchPublisher = scanner.nextLine();

        findByPublisher(books, searchPublisher);

        int searchYear;

        while (true) {

            try {

                System.out.print("\nEnter year: ");
                searchYear = scanner.nextInt();

                break;

            } catch (InputMismatchException e) {

                System.out.println("Error: Year must be an integer.");
                scanner.nextLine();
            }
        }

        findAfterYear(books, searchYear);

        scanner.close();
    }
}