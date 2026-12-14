package conditional;

import java.util.Scanner;

public class tax {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter your salary");
        float sal=sc.nextFloat();

        if(sal<500000){
            System.out.println("tu kya degaa tax tujhe to khud chandaa mil rha");
        }
        else if(sal>=500000 && sal<1000000){
            System.out.println("You ned to pay tax "+(0.2*sal));
        }
        else{
            System.out.println("You need to pay tax "+(0.3*sal));
        }
    }
}
