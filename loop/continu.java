package loop;

import java.util.Scanner;

public class continu {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        do{
            System.out.println("Enter the number");
            int n=sc.nextInt();

            if(n%10==0){
                continue;
            }
            System.out.println("You enter "+n);
        }while(true);
    }
}
