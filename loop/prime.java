package loop;

import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the number");
        int n=sc.nextInt();
        int p=0;

        if(n<=1){
            p++;
        }
        else{
            for(int i=2;i<=Math.sqrt(n);i++){
                if(n%i==0){
                    p++;
                }
            }
        }

        if(p==0){
            System.out.println(n+" is prime");
        }
        else{
            System.out.println(n+" is not prime");
        }
    }
}
