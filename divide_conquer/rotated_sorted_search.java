package divide_conquer;

import java.util.Scanner;

public class rotated_sorted_search {
    public static void print(int arr[]){
        System.out.println("The elements of array are ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void search(int arr[],int s,int e,int k){
        if(s>e){
            System.out.println(k+" is not present");
            return;
        }

        int m=(s+e)/2;

        if(arr[m]==k){
            System.out.println(k+" is present at index "+m);
            return;
        }

        if(arr[s]<=arr[m]){
            if(arr[s]<=k && arr[m]>=k){
                search(arr, s, m-1, k);
            }
            else{
                search(arr, m+1, e, k);
            }

        }
        else{
            if(arr[m]<=k && arr[e]>=k){
                search(arr, m+1, e, k);
            }
            else{
                search(arr, s, m-1, k);
            }
        }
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
        System.out.println("Enter the serching element");
        int k=sc.nextInt();
        search(arr, 0, n-1, k);
    }
}
