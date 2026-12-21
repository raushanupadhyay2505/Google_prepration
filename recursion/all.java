package recursion;

import java.util.Map;
import java.util.Scanner;

import variables.sum;

public class all {
    public static void print(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        System.out.print(n+" ");
        print(n-1);
    }

    public static void inc_print(int n){
        if(n==1){
            System.out.print(n+" ");
            return;
        }
        inc_print(n-1);
        System.out.print(n+" ");
    }

    public static int fact(int n){
        if(n==0 || n==1){
            return 1;
        }

        int f=n*fact(n-1);
        return f;
    }

    public static int sum(int n){
        if(n==1){
            return 1;
        }

        int s=n+sum(n-1);
        return s;
    }

    public static int fib(int n){
        if(n==1 || n==0){
            return n;
        }

        int f=fib(n-1)+fib(n-2);
        return f;
    }

    public static boolean sorted(int arr[],int i){
        if(i==arr.length-1){
            return true;
        }

        if(arr[i]>arr[i+1]){
            return false;
        }
        return sorted(arr, i+1);
    }

    public static void first_ocerance(int arr[],int i,int k){
        if(i==arr.length){
            System.out.println(k+" is not present");
            return;
        }

        if(arr[i]==k){
            System.out.println(k+" is present at index "+i);
            return;
        }

        first_ocerance(arr, i+1, k);
    }

    public static int last_occurance(int arr[],int i,int k){
        if(i==arr.length){
            return -1;
        }

        int p=last_occurance(arr, i+1, k);

        if(p==-1 && arr[i]==k){
            return i;
        }

        return p;
        
    }

    public static int power(int x,int n){
        if(n==0){
            return 1;
        }

        int r=x*power(x,n-1);

        return r;
    }

    public static int power1(int x,int n){
        if(n==0){
            return 1;
        }

        int a=power1(x,n/2);
        int b=a*a;

        if(n%2!=0){
            b=x*b;
        }
        return b;
    }

    public static int tiling_problem(int n){
        if(n==1 || n==0){
            return 1;
        }

        int h=tiling_problem(n-1);
        int v=tiling_problem(n-2);

        return h+v;
    }

    public static void remove_duplicate(String s,int i,StringBuilder str,boolean map[]){
        if(i==s.length()){
            System.out.println("The new string is "+str);
            return;
        }

        char c=s.charAt(i);

        if(map[c-'a']==true){
            remove_duplicate(s, i+1, str, map);
        }
        else{
            map[c-'a']=true;
            remove_duplicate(s, i+1, str.append(c), map);
        }
    }

    public static int pairing(int n){
        if(n==1 || n==2){
            return n;
        }

        //single
        int f1=pairing(n-1);

        //pair
        int f2=pairing(n-2);
        int pair=(n-1)*f2;

        return f1+pair;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();

        //print(n);

        //inc_print(n);

        //System.out.println("The factorial of "+n+" is "+fact(n));

        //System.out.println("The sum of 1st "+n+" number is "+sum(n));


        //System.out.println("The fibonacci of "+n+" is "+fib(n));

        // int arr[]=new int[n];

        // System.out.println("Enter the elements of array");
        // for(int i=0;i<n;i++){
        //     arr[i]=sc.nextInt();
        // }

        // //System.out.println(sorted(arr, 0));

        // System.out.println("Enter the searching element");
        // int k=sc.nextInt();

        // //first_ocerance(arr, 0, k);

        // System.out.println(last_occurance(arr, 0, k));

        // System.out.println("Enter the base");
        // int x=sc.nextInt();

        // System.out.println(x+"^"+n+" = "+power(x, n));
        //System.out.println(x+"^"+n+" = "+power1(x, n));

        //System.out.println("The number of ways are "+tiling_problem(n));
        
        // System.out.println("Enter the string");
        // String s=sc.nextLine();

        // remove_duplicate(s, 0, new StringBuilder(""), new boolean[26]);

        System.out.println("The number of ways are "+pairing(n));

    }
}
