public class Book {
    private int ISBN;//bookid
    private String bookTitle;
    private int numberOfPages;
    private static int count = 0;

    public Book(int ISBN, String bookTitle, int numberOfPages) {
        this.ISBN = ISBN;
        this.bookTitle = bookTitle;
        this.numberOfPages = numberOfPages;
        count++;
    }

    public Book() {
    }

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    public void setNumberOfPages(int numberOfPages) {
        this.numberOfPages = numberOfPages;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Book.count = count;
    }

    @Override
    public String toString() {
        return "Book id= " + ISBN + " " + "Book title= " + bookTitle + " " + "Book page number= " + numberOfPages;//override because objectclass tostring method is already define
    }

    public int compareToBook(Book B)//passed object of book here Book objectype and b varuable like int b
    {
        if (this.numberOfPages > B.numberOfPages) {
            return 1;
        } else if (this.numberOfPages == B.numberOfPages) {
            return 0;
        } else {
            return -1;
        }


    }



    }


