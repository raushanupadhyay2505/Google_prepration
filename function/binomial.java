package function;

import java.util.Scanner;

public class binomial {

    public static int fact(int n){
        int f=1;

        for(int i=2;i<=n;i++){
            f=f*i;
        }

        return f;
    }

    public static void binomial(int n,int r){
        System.out.println(n+"C"+r+" = "+(fact(n)/(fact(r)*fact(n-r))));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=sc.nextInt();

        System.out.println("Enter the value of r");
        int r=sc.nextInt();

        binomial(n, r);
    }
}
