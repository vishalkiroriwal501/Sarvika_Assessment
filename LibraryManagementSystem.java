
import java.util.ArrayList;
import java.util.Scanner;

class Book {

    private String title;
    private String author;
    private int boroBook;
    private int totalBooks;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.totalBooks = 1;
        this.boroBook = 0;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    // if someone boro book from library
    public void boroBook() {
        if (totalBooks > 0) {
            boroBook++;
            totalBooks--;
            System.out.println("book boro done: " + title);
        } else {
            System.out.println("books not available ");
        }
    }

    // if someone return book to library
    public void returnBook() {
        if (boroBook > 0) {
            boroBook--;
            totalBooks++;
            System.out.println("book return done: " + title);
        } else {
            System.out.println("no book to return");
        }
    }

    public void showBooks() {
        System.out.println("\\n"
                +
                "Title: " + title + "\nAuthor: " + author + "\\n"
                +
                ", Available Books: " + totalBooks + "\\n"
                +
                ", Boroed Books: " + boroBook);
    }
}

class library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        
        System.out.println("book added: " + book.getTitle());
    }

    public void searchBooks(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.showBooks();
                System.out.println("book found: " + title);
                return;
            } else {
                System.out.println("book not found: " + title);
            }
        }
    }

    public void searchAuthor(String author) {
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) {
                b.showBooks();
                System.out.println("author found: " + author);
                return;
            } else {
                System.out.println("author not found: " + author);
            }
        }
    }

    public void boroBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.boroBook();
                return;
            }
        }
        System.out.println("book not found: " + title);
    }

    public void returnBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                b.returnBook();
                return;
            }
        }
        System.out.println("book not found: " + title);
    }

    public void bookStock() {
        if (books.isEmpty()) {
            System.out.println("no books found ");

        } else {
            for (Book b : books) {
                System.out.println("Booklist: ");
                b.showBooks();
            }
        }
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        library lib= new library();

        int choose;
        do { 
             System.out.println("Welcome to liberary");
            System.out.println("1. Add Book");
            System.out.println("2. Search Title");
            System.out.println("3. Search Author");
            System.out.println("4. boro Book");
            System.out.println("5. Return Book");
            System.out.println("6. BookList");
            System.out.println("0. Exit");
            System.out.print("choose from upper items: ");

            choose = sc.nextInt();
            sc.nextLine();

            switch (choose) {
                case 1:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();
                    Book book = new Book(title, author);
                    lib.addBook(book);
                    break;
                case 2:
                    System.out.print("Search book title : ");
                    String searchTitle = sc.nextLine();
                    lib.searchBooks(searchTitle);
                    break;
                case 3:
                    System.out.print("Search author book : ");
                    String searchAuthor = sc.nextLine();
                    lib.searchAuthor(searchAuthor);
                    break;
                case 4:
                    System.out.print("Enter book title to boro: ");
                    String boroTitle = sc.nextLine();
                    lib.boroBook(boroTitle);
                    break;
                case 5:
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    lib.returnBook(returnTitle);
                    break;
                case 6:
                    lib.bookStock();
                    break;
                case 0:
                    System.out.println("You want to exit");
                    System.exit(0);
                default:
                    System.out.println("Invalid click");
            }


        } while (choose!=0);
        sc.close();
    }

}
