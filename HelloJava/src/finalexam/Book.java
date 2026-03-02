package finalexam;

import java.util.ArrayList;

public class Book {
    String title; String author;
    int numberOfAvailableCopies;
    public Book(String title, String author, int numberOfAvailableCopies) {
        this.title = title; this.author = author;
        this.numberOfAvailableCopies = numberOfAvailableCopies;
    }
    void buyBook() throws BookoutofStock
    {
        if(numberOfAvailableCopies==0)

            throw new BookoutofStock("the number of copies is 0");


    }

    public static void main(String[] args) {
        Book b=new Book("ji","j",0);
        try {
            b.buyBook();
        }catch (BookoutofStock e1)
        {
            System.out.println(e1.getMessage());
        }
    }
}
class BookoutofStock extends Exception
{

    public BookoutofStock( String s1) {
        super(s1);
    }
}
class Library {
    ArrayList<Book> books;

    Library() {
        books = new ArrayList<>();
    }

    void addBook(Book book) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).title.equals(book.title)) {
                return;
            }
        }
        books.add(book);
    }

    void buyBook(String bookTitle) {
        for (int i = 0; i < books.size(); i++) {
            Book b = books.get(i);
            if (b.title.equals(bookTitle)) {
// Write your code here
                try {
                    b.buyBook();
                    books.set(i, new Book(b.title, b.author, b.numberOfAvailableCopies - 1));
                    break;
                } catch (BookoutofStock f) {
                    System.out.println("no books");
                }
            }
        }
    }
}
