package divide_conquer;

import java.util.Scanner;

public class merge_sort {
    public static void print(int arr[]){
        System.out.println("The elements of array are ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void merge_sort(int arr[],int s,int e){
        if(s>=e){
            return;
        }
        int m=(s+e)/2;
        merge_sort(arr, s, m);
        merge_sort(arr, m+1, e);

        merge(arr,s,m,e);
    }

    public static void merge(int arr[],int s,int m,int e){
        int temp[]=new int[e-s+1];
        int i=s;
        int j=m+1;

        int k=0;

        while(i<=m && j<=e){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
                k++;
            }
            else{
                temp[k]=arr[j];
                j++;
                k++;
            }
        }

        while(i<=m){
            temp[k++]=arr[i++];
        }
        while(j<=e){
            temp[k++]=arr[j++];
        }

        for(k=0,i=s;k<temp.length;i++,k++){
            arr[i]=temp[k];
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
        merge_sort(arr, 0, n-1);
        print(arr);
    }
}
