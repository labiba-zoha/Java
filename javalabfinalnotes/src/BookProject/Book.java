package BookProject;

public class Book {
    private int ISBN;
    private String booktilte;
    private int numberofpages;
    private static int count=0;

    public Book(int ISBN, String booktilte, int numberofpages) {
        this.ISBN = ISBN;
        this.booktilte = booktilte;
        this.numberofpages = numberofpages;

    }

    public Book() {
    }

    public int getISBN() {
        return ISBN;
    }

    public void setISBN(int ISBN) {
        this.ISBN = ISBN;
    }

    public String getBooktilte() {
        return booktilte;
    }

    public void setBooktilte(String booktilte) {
        this.booktilte = booktilte;
    }

    public int getNumberofpages() {
        return numberofpages;
    }

    public void setNumberofpages(int numberofpages) {
        this.numberofpages = numberofpages;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Book.count = count;
    }

    public  boolean equal(Book b)
    {
        if(this.ISBN==b.ISBN&&this.numberofpages==b.numberofpages&& this.booktilte.equals(b.booktilte))
        {
            return true;
        }
        else
        {
            return  false;
        }
    }

    @Override
    public String toString() {
        return "Book{" +
                "ISBN=" + ISBN +
                ", booktilte='" + booktilte + '\'' +
                ", numberofpages=" + numberofpages +
                '}';
    }
    public  int compareto(Book b)
    {
        if(this.numberofpages>b.numberofpages)
        {
            return 1;
        }
        else if (this.numberofpages==b.numberofpages)
            {
                return  0;

            }
            else
            {
                return -1;
            }



    }
}
