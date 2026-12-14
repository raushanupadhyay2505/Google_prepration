package variables;

import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the side of square");

        int a=sc.nextInt();
        int s=a*a;

        System.out.println("The area of square is "+s);
    }
}
