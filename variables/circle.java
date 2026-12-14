package variables;

import java.util.Scanner;

public class circle {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the radius of circle");

        float r=sc.nextFloat();

        float area= (float)(3.14*r*r);

        System.out.println("The area of circle is "+ area);
    }
}
