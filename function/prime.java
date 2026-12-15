package function;

import java.util.Scanner;

public class prime {
    public static void check(int n){
        if(n<=1){
            System.out.println(n+" is not prime");
            return;
        }

        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                System.out.println(n+" is not prime");
                return;
            }
        }

        System.out.println(n+" is prime");
        return;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();

        check(n);
    }
}
