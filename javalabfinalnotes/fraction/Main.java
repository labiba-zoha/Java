import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);
        //System.out.println("First number");
        System.out.println("enter the First number Numerator");
        int num1=input.nextInt();
        System.out.println("Enter the First number demonator");
        int deno1=input.nextInt();
        //System.out.println("Second number");
        System.out.println("enter the Second number Numerator");
        int num2=input.nextInt();
        System.out.println("Enter the Second  number Demonator");
        int deno2=input.nextInt();


           while (true) {

               Fraction f1 = new Fraction(num1, deno1);
               Fraction f2 = new Fraction(num2, deno2);
               System.out.println("\nChoose operation:");
               System.out.println("1. Add");
               System.out.println("2. Subtract");
               System.out.println("3. Multiply");
               System.out.println("4. Divide");
               System.out.println("5. Exit");
               int choice;
               System.out.println("enter the choice");
               choice = input.nextInt();

               switch (choice) {

                   case 1:
                       f1.add(f2);
                       System.out.println("Result after addition: " + f1.toString());
                       break;
                   case 2:
                       f1.sub(f2);
                       System.out.println("Result after subtraction: " + f1.toString());
                       break;
                   case 3:
                       f1.multi(f2);
                       System.out.println("Result after multiplication: " + f1.toString());
                       break;
                   case 4:
                       f1.division(f2);
                       System.out.println("Result after division: " + f1.toString());
                       break;
                   case 5:
                       return;
                   // break;
                   default: {
                       System.out.println("wrong choice enter again");
                   }


               }
           }
        }



    }

