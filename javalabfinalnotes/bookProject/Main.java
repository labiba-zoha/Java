import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Book> books=new ArrayList<Book>();

    public static void displayAll()
    {
        for(Book y:books)
        {
            System.out.println(y.toString());
        }
    }
    public static boolean isHeavier(Book b)
    {
        boolean flag=false;
        if(b.getNumberOfPages()>500)
        {
            flag=true;
        }
        return flag;
    }
    public static void sortByAlphate() {
        for (int i = 0; i < books.size(); i++) {
            for (int j = i; j < books.size(); j++) {
                if ((books.get(i).getBookTitle().compareTo(books.get(j).getBookTitle()) )> 0) {
                    Book temp = books.get(i);
                    books.set(i, books.get(j));
                    books.set(j, temp);

                    //means taking case i came after j depens on ascii value


                }
            }

        }
    }
    public static void sortBYpages()
    {
        for(int i=0;i<books.size();i++)
        {
            for(int j=i;j<books.size();j++)
            {
                if(books.get(i).getNumberOfPages()>books.get(j).getNumberOfPages())
                {
                    Book temp=books.get(i);
                    books.set(i,books.get(j));
                    books.set(j,temp);
                }
            }
        }
    }
    public static void findbook(String p)
    {
        boolean flag =false;
        for(Book y:books)
        {
            if(y.getBookTitle().equalsIgnoreCase(p))
            {
                System.out.println(y.toString());
                flag=true;
            }
        }
        if(flag==false)
        {
            System.out.println("book not found");
        }
    }
    public  static Book findmax()
    {
        Book max=books.get(0);
        for(int i=0;i<books.size();i++)
        {
           if(books.get(i).getNumberOfPages()>max.getNumberOfPages())
           {
               max=books.get(i);
           }
        }
        return max;
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        while(true)
        {
            System.out.println("Enter 1. to open the door of magic the World of Books ");
            System.out.println("Enter 0 to leave the magical world .I hope u add fun !!");
            int x=input.nextInt();
            if(x==0)
            {
                System.out.println("Exiting.........");
                break;
            }
            else if (x==1)
            {
                System.out.println("Enter the book ID");
                int id=input.nextInt();
                input.nextLine();
                System.out.println("Enter the book title");
                String type=input.nextLine();
                System.out.println("Enter book number of pages");
                int pages=input.nextInt();
                Book b=new Book(id,type,pages);
                books.add(b);
                System.out.println("Added sucessfully");



            }
        }
        System.out.println("the total number of books= "+ Book.getCount() );
        //static method canbe called without creationg object as compiler firse compile static method syntax book.get
        System.out.println("displaying all book information");
        displayAll();
        System.out.println("compare two books based on theor pages");
       int res=books.get(0).compareToBook(books.get(1));//here books.get(0) is this. class and books.get(1) is the parameteer passed copareTO(books.get(1)

        if(res==1)
        {
            System.out.println("book 1 has more pages");
        }
        else if(res==0)
        {
            System.out.println("book has same pages");

        }
        else
        {
            System.out.println("book 2 has more pages");
        }
        System.out.println("check which book is heavier");
        for(Book z:books)
        {
            if(isHeavier(z))
            {
                System.out.println(z.toString());
            }
        }
        System.out.println("enter 2 to sort by title \n and enter 3 to sort by pages\n Enter 4 to search book \n Enter 5 to find the book with most pages and 7 to exit\n");

        while(true)
        {
            int y=input.nextInt();
            input.nextLine(); // comsume the newline

            if(y==7)
            {
                System.out.println("Exiting.........");
                break;
            }
            else if (y==2)
            {
                System.out.println("books sorted by title");
                sortByAlphate();
                for(Book b:books)
                {
                    System.out.println(b.toString());
                }

            } else if (y==3)
            {
                System.out.println("books sorted by pages");
                sortBYpages();
                for(Book b:books)
                {
                    System.out.println(b.toString());
                }

            }
            else if(y==4)
            {
                System.out.println("enter the book tile u want to find ");
                String name=input.nextLine();
                findbook(name);


            }
            else if(y==5)
            {
                System.out.println("Showing the book with most page");
                System.out.println(findmax().toString());
            }

        }


    }
}
