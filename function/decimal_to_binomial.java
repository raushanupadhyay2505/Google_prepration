package function;

import java.util.Scanner;

public class decimal_to_binomial {
    public static void check(int n){
        int s=0;
        int i=0;
        while(n>0){
            s=s+((n%2)*(int)Math.pow(10,i));
            i++;
            n=n/2;
        }

        System.out.println("The value is "+s);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();

        check(n);
    }
}
