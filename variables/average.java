package variables;

import java.util.Scanner;

public class average {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st number");
        int a=sc.nextInt();

        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();

        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();

        System.out.println("The average is "+(a+b+c)/3);
    }
}
