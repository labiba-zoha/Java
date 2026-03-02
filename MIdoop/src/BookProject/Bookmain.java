package BookProject;

import java.util.ArrayList;
import java.util.Scanner;

public class Bookmain {
    public static ArrayList<Book>books =new ArrayList<>();
    public static boolean alreadyexits( Book b)
    { boolean flag=false;
        for(int i=0;i<books.size();i++)
        {
            if(books.get(i).equal(b)==true)
            {
                flag=true;
                break;
            }
        }
        return  flag;
    }
    public static Book findmaxpagesbook()
    {   Book max=books.get(0);
        for(int i=0;i<books.size();i++)
        {
            if(books.get(i).getNumberofpages()>max.getNumberofpages())
            {
                max=books.get(i);
            }
        }
        return max;
    }
    public static Book secondhighestbook()
    {
        Book first=books.get(0);
        Book second=books.get(0);
        for(int i=0;i<books.size();i++)
        {
            if(books.get(i).getNumberofpages()>first.getNumberofpages())
            {
                second=first;
                first=books.get(i);
            }
            else if( books.get(i).getNumberofpages()> second.getNumberofpages() && books.get(i).getNumberofpages()!=first.getNumberofpages())
            {
                second=books.get(i);
            }
        }
        return  second;
    }
    public static void sortbyid()
    {
        Book temp;
        for(int i=0;i<books.size();i++)
        {
            for(int j=i+1;j<books.size();j++)
            {
                if(books.get(i).getISBN()>books.get(j).getISBN())
                {
                    temp=books.get(i);
                    books.set(i,books.get(j));
                    books.set(j,temp);
                }
            }
        }
    }

    public static void dispalyall()
    {
        for(Book b:books)
        {
            System.out.println(b.toString());
        }
    }
    public static boolean isHeavier(Book b)
    {
        boolean flag =false;

        if(b.getNumberofpages()>500)
        {
            flag=true;
        }
        return flag;
    }
    public static void findbook(String s)
    {  boolean flag=false;
        for(int i=0;i<books.size();i++)
        {
            if(books.get(i).getBooktilte().equalsIgnoreCase(s))
            {   flag=true;
                System.out.println(books.get(i).toString());

                //break;
            }
        }
        if(flag==false)
        {
            System.out.println("book not found sorry");
        }
    }

    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int x;
       while(true)
       {  System.out.println("enter 1 to add");
           System.out.println("enter 0 exit ");
           x= input.nextInt();

           if(x==0)
           {
               break;
           }
           else if (x==1)
           {
              String name;
              int idno;
              int pages;
               System.out.println("enter the book id");
               idno=input.nextInt();
               System.out.println("enter the book name");
               name= input.next();
               System.out.println("enter the book pages");
               pages=input.nextInt();
               Book b=new Book(idno,name,pages);
               if(alreadyexits(b)==true)
               {
                   System.out.println("alreay exits in the list");

                }
               else {
                   books.add(b);
               }

           }
       }
       dispalyall();
        System.out.println("the maxium book");
        System.out.println(findmaxpagesbook().toString());
        System.out.println("the  second maxium book");
        System.out.println(secondhighestbook().toString());
        sortbyid();
        System.out.println();
        dispalyall();
        System.out.println();
        System.out.println(" checking the compare method");
        int res=books.get(0).compareto(books.get(1));
        if(res==1)
        {
            System.out.println("1");
            System.out.println("book 0 has bmore pagesthan book1 ");

        } else if (res==0) {

            System.out.println("0");
            System.out.println("book 0 has same book1 ");
        }
        else
        {
            System.out.println("-1");
            System.out.println("book 1 has bmore pagesthan book 0 ");
        }
        System.out.println();
        System.out.println("checking is heavier method");
        for(int i=0;i<books.size();i++)
        {
            if(isHeavier(books.get(i)))
            {
                System.out.println(books.get(i).toString());
            }
        }
        String mystiey;
        mystiey=input.next();
        findbook(mystiey);


    }
}
