package function;

import java.util.Scanner;

public class range_prime {

    public static void check(int a,int b){
        for(int i=a;i<=b;i++){
            int p=0;
            if(i<=1){
                p++;
            }
            else{
                for(int j=2;j<=Math.sqrt(i);j++){
                    if(i%j==0){
                        p++;
                        break;
                    }
                }
            }

            if(p==0){
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the 1st range");
        int a=sc.nextInt();

        System.out.println("Enter the 2nd range");
        int b=sc.nextInt();

        check(a, b);
    }
}
