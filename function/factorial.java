package function;

import java.util.Scanner;

public class factorial {

    public static void factorial(int n){
        int f=1;

        for(int i=2;i<=n;i++){
            f=f*i;
        }
        System.out.println("The factorial of "+n+" is "+f);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();

        factorial(n);
    }
}
