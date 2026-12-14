package conditional;

import java.util.Scanner;

public class faill_pass {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter yor marks");
        int m=sc.nextInt();

        String r= m>=33 ? "Pass" : "fail";

        System.out.println(r);
    }
}
