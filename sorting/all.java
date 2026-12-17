package sorting;

import java.util.Scanner;

public class all {

    public static void print(int arr[]){
        System.out.println("The elements of array are ");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    public static void bubble_sort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int t=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=t;
                }
            }
        }
    }

    public static void selection(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int a=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[a]){
                    a=j;
                }
            }
            int t=arr[a];
            arr[a]=arr[i];
            arr[i]=t;

        }
        
    }

    public static void insertion(int arr[]){
        for(int i=1;i<arr.length;i++){
            int j;
            int a=arr[i];
            for(j=i-1;j>=0;j--){
                if(a<arr[j]){
                    arr[j+1]=arr[j];
                }
                else{
                    break;
                }
            }
            j++;
            arr[j]=a;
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

        //bubble_sort(arr);

        //selection(arr);
        insertion(arr);
        print(arr);
    }
}
