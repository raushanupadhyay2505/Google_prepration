package conditional;

import java.util.Scanner;

public class three_largest {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("Enter 1st number");
        int a=sc.nextInt();

        System.out.println("Enter 2nd number");
        int b=sc.nextInt();

        System.out.println("Enter the 3rd number");
        int c=sc.nextInt();

        if(a>b && a>c){
            System.out.println(a+" is greater");
        }
        else if(b>c && b>a){
            System.out.println(b+" is greater");
        }
        else{
            System.out.println(c+" is greater");
        }
    }
}
