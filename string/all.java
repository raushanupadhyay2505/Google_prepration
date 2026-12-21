package string;

import java.util.Scanner;

public class all {

    public static void all_character(String s){
        System.out.println("The characters of sting are");

        for(int i=0;i<s.length();i++){
            System.out.print(s.charAt(i)+" ");
        }
        System.out.println();
    }

    public static void palindrom(String s){
        int f=0;
        int l=s.length()-1;

        while(f<l){
            if(s.charAt(f)!=s.charAt(l)){
                System.out.println(s+" is not palindrom");
                return;
            }
            f++;
            l--;
        }
        System.out.println(s+" is palindrom");
    }

    public static void sortest_path(String s){
        int x=0;
        int y=0;

        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='e'){
                x=x+1;
            }
            else if(s.charAt(i)=='w'){
                x=x-1;
            }
            else if(s.charAt(i)=='n'){
                y=y+1;
            }
            else{
                y=y-1;
            }
        }

        long d=x*x+y*y;

        System.out.println("The sortest distance is "+(Math.sqrt(d)));
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the string");
        String s=sc.nextLine();

        System.out.println(s);
        //System.out.println(n1.length());

        // System.out.println("Enter the 2nd name");
        // String n2=sc.nextLine();

        // String name=n1+" "+n2;

        // System.out.println(name);

        //all_character(s);
        //palindrom(s);
        sortest_path(s);
    }
}
