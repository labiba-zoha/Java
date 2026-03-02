package IcecreamProject;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Icecream I1 = new Icecream("Vanilla", "Polar", 250.0);
        // Icecream I2 = new Icecream("Vanilla", "Igloo", 250.0);
        // System.out.println(I1.equals(I2)); 
        ArrayList<Icecream> icecreams = new ArrayList<Icecream>();
        for(int i = 0; i<3; i++){
            System.out.println("Type: ");
            String type = input.next();
            System.out.println("Company: ");
            String company = input.next();
            System.out.println("Price: ");
            double price = input.nextDouble();
            Icecream I = new Icecream(type, company, price);
            icecreams.add(I);
        }
        for(Icecream I: icecreams){
            System.out.println(I.toString());
        }
    }
}
