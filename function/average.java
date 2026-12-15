package function;

import java.util.Scanner;

public class average {

    public static void aver(int a, int b,int c){
        System.out.println("The average is "+((a+b+c)/3));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st value");
        int a=sc.nextInt();

        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();

        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();

        aver(a, b, c);
    }
}
