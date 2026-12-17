package array;

import java.util.Scanner;

public class all {

    public static void print(int arr[]){
        System.out.println("The elements of array are");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void leaner_search(int arr[],int k){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==k){
                System.out.println(k+" is present at index "+i);
                return;
            }
        }
        System.out.println(k+" is not present");
    }

    public static void greatest(int arr[]){
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;

        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
            }
            if(min>arr[i]){
                min=arr[i];
            }
        }

        System.out.println("The maximum is "+max);
        System.out.println("The minimum is "+min);
    }

    public static void binary_search(int arr[],int k){
        int s=0;
        int l=arr.length-1;

        while(s<=l){
            int m=(s+l)/2;

            if(arr[m]==k){
                System.out.println(k+" is present at index "+m);
                return;
            }
            else if(arr[m]>k){
                l=m-1;
            }
            else{
                s=m+1;
            }
        }
        System.out.println(k+" is not present");
    }

    public static void reverse(int arr[]){
        int s=0;
        int l=arr.length-1;

        while(s<l){
            int t=arr[s];
            arr[s]=arr[l];
            arr[l]=t;

            s++;
            l--;
        }
    }

    public static void pairs(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                System.out.print("("+arr[i]+","+arr[j]+") ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void sub_array(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                System.out.print("(");
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                }
                System.out.print(") ");
            }
            System.out.println();
        }
    }

    public static void sum_sub_array(int arr[]){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            int s=0;
            for(int j=i;j<arr.length;j++){
                
                s=s+arr[j];
                if(max<s){
                    max=s;
                }

            }
        }
        System.out.println("The maximum sum is "+max);
    }

    public static void prifix_sum(int arr[]){
        int arr1[]=new int[arr.length];
        arr1[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            arr1[i]=arr[i]+arr1[i-1];
        }

        int max=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int c=0;
                if(i==0){
                    c=arr[j];
                }
                else{
                    c=arr[j]-arr[i-1];
                }

                if(max<c){
                    max=c;
                }
            }
        }
        System.out.println("The maximum sum is "+max);
    }

    public static void kiddans(int arr[]){
        int max=Integer.MIN_VALUE;
        int c=0;

        for(int i=0;i<arr.length;i++){
            c=c+arr[i];
            if(max<c){
                max=c;
            }
            if(c<0){
                c=0;
            }
        }

        System.out.println("The maximum sum is "+max);
    }

    public static void trapping_rain(int arr[]){
        int n=arr.length;
        int arrl[]=new int[n];
        arrl[0]=arr[0];

        for(int i=1;i<arr.length;i++){
            arrl[i]=Math.max(arr[i],arrl[i-1]);
        }

        int arrr[]=new int[n];
        arrr[n-1]=arr[n-1];

        for(int i=n-2;i>=0;i--){
           arrr[i]=Math.max(arr[i],arrr[i+1]);
        }

        int max=0;

        for(int i=0;i<n;i++){
            int h=Math.min(arrl[i],arrr[i]);

            max=max+(h-arr[i]);
        }

        System.out.println("The maximum water is "+max);
    }

    public static void stock(int arr[]){
        int max=0;
        int buy=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            int s=0;
            if(buy<arr[i]){
                s=arr[i]-buy;
            }
            else{
                buy=arr[i];
            }

            if(max<s){
                max=s;
            }
        }
        System.out.println("The maximum profit is "+max);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n=sc.nextInt();

        int arr[]=new int[n];

        System.out.println("Enter the elements of array");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        print(arr);

        // System.out.println("Enter the serching element");
        // int k=sc.nextInt();

        // leaner_search(arr, k);

        //greatest(arr);

        //binary_search(arr, k);

        // reverse(arr);
        // print(arr);

        //pairs(arr);
        //sub_array(arr);

        //sum_sub_array(arr);
        //prifix_sum(arr);
        //kiddans(arr);
        //trapping_rain(arr);
        stock(arr);
    }
}
