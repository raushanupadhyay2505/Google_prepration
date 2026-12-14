package variables;

import java.util.Scanner;

public class tax {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the price of pen");
        float pen=sc.nextFloat();

        System.out.println("Enter the price of pencile");
        float penc=sc.nextFloat();

        System.out.println("Enter the price of ers");
        float ers=sc.nextFloat();

        double price= pen+ penc + ers;

        System.out.println("The price without tax "+price);

        double total= price+(0.18f*price);

        System.out.println("The total price after tax is "+total);
    }
}
