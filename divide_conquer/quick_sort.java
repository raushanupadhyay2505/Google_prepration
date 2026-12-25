package divide_conquer;

import java.util.Scanner;

public class quick_sort {
    public static void print(int arr[]){
        System.out.println("The elements of array are");

        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void quick_sort(int arr[],int s,int e){
        if(s>=e){
            return;
        }

        int p=partision(arr,s,e);
        quick_sort(arr, s, p-1);
        quick_sort(arr, p+1, e);
    }

    public static int partision(int arr[],int s,int e){
        int p=arr[e];
        int i=s-1;

        for(int j=s;j<e;j++){
            if(arr[j]<=p){
                i++;
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        i++;
        int temp=p;
        arr[e]=arr[i];
        arr[i]=temp;
        return i;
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
        quick_sort(arr, 0, n-1);
        print(arr);

    }
}
