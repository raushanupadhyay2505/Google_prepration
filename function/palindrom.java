package function;

import java.util.Scanner;

public class palindrom {
    public static boolean check(int n){
        int p=n;
        int r=0;

        while(n!=0){
            r=r*10+(n%10);
            n=n/10;
        }

        if(p==r){
            return true;
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();

        System.out.println(check(n));
    }
}
