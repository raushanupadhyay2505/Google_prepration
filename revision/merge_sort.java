package revision;

import java.util.Scanner;

public class merge_sort {
    public static void print(int arr[]){
        System.out.println("The elements of array are");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void merger_sort(int arr[],int s,int e){
        if(s>=e){
            return;
        }
        int m=(s+e)/2;

        merger_sort(arr, s, m);
        merger_sort(arr, m+1, e);
        merger(arr,s,m,e);
    }

    public static void merger(int arr[],int s,int m,int e){
        int t[]=new int[e-s+1];
        int i=s;
        int j=m+1;
        int k=0;

        while(i<=m && j<=e){
            if(arr[i]<arr[j]){
                t[k]=arr[i];
                i++;
            }
            else{
                t[k]=arr[j];
                j++;
            }
            k++;
        }

        while(i<=m){
            t[k++]=arr[i++];
        }
        while(j<=e){
            t[k++]=arr[j++];
        }

        for(k=0,i=s;k<t.length;i++,k++){
            arr[i]=t[k];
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
        merger_sort(arr, 0, n-1);
        print(arr);
    }
}
