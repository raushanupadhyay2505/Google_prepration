package conditional;

import java.util.Scanner;

public class calculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter '+' if you want to add or '-' for substraction or '*' for multiply or '/' for divide ");
        char c=sc.next().charAt(0);

        System.out.println("Enter the 1st number");
        int a=sc.nextInt();

        System.out.println("Enter the 2nd number");
        int b=sc.nextInt();

        switch(c){

            case '+' : System.out.println(a+" + "+b+" = "+(a+b));
            break;

            case '-' : System.out.println(a+" - "+b+" = "+(a-b));
            break;

            case '*' : System.out.println(a+" X "+b+" = "+(a*b));
            break;

            case '/' : System.out.println(a+" / "+b+" = "+(a/b));
            break;

            default:
                System.out.println("Wromg input");

        }
    }
}
