package conditional;

import java.util.Scanner;

public class fever {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature");
        float t=sc.nextInt();

        if(t>=100){
            System.out.println("You have fever");
        }
        else{
            System.out.println("You don't have fever");
        }
    }
}
