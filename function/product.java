package function;

import java.util.Scanner;

public class product {
    public static void pro(int a,int b){
        System.out.println(a+"X"+b+" = "+(a*b));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the value of a");
        int a=sc.nextInt();

        System.out.println("Enter the value of b");
        int b=sc.nextInt();

        pro(a, b);

    }
}
