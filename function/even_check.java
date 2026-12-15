package function;

import java.util.Scanner;

public class even_check {
    public static boolean check(int a){
        if(a%2==0){
            return true;
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int a=sc.nextInt();

        System.out.println(check(a));
    }
}
