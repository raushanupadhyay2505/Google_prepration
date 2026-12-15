package function;

import java.util.Scanner;

public class binary_to_decimal {
    public static void check(int n){
        int s=0;
        int i=0;
        while(n>0){
            s=s+((n%10)*(int)(Math.pow(2,i)));
            n=n/10;
            i++;
        }

        System.out.println("The value is "+s);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the value");
        int n=sc.nextInt();

        check(n);
    }
}
