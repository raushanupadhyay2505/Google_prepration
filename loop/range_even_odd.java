package loop;

import java.util.Scanner;

public class range_even_odd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the 1st value");
        int a=sc.nextInt();

        System.out.println("Enter the 2nd value");
        int b=sc.nextInt();

        int s_e=0;
        int s_o=0;

        for(int i=a;i<=b;i++){
            if(i%2==0){
                s_e+=i;
            }
            else{
                s_o+=i;
            }
        }

        System.out.println("The even sum is "+s_e);
        System.out.println("The sum of odd is "+s_o);
    }
}
