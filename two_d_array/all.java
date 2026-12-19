package two_d_array;

import java.util.Scanner;

public class all {

    public static void print(int arr[][]){
        System.out.println("The 2d array are");

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void spiral(int arr[][]){
        int r_s=0;
        int r_e=arr.length-1;

        int c_s=0;
        int c_e=arr[0].length-1;

        while(r_s<=r_e && c_s<=c_e){
            for(int i=c_s;i<=c_e;i++){
                System.out.print(arr[r_s][i]+" ");
            }
            r_s++;

            for(int i=r_s;i<=r_e;i++){
                System.out.print(arr[i][c_e]+" ");
            }
            c_e--;

            if(r_s<=r_e){
                for(int i=c_e;i>=c_s;i--){
                    System.out.print(arr[r_e][i]+" ");
                }
                r_e--;
            }

            if(c_s<=c_e){
                for(int i=r_e;i>=r_s;i--){
                    System.out.print(arr[i][c_s]+" ");
                }
                c_s++;
            }
        }
    }

    public static void digonal_sun(int arr[][]){
        int s=0;

        for(int i=0;i<arr.length;i++){
            s=s+arr[i][i];
            if(i!=arr.length-1-i){
                s=s+arr[i][arr.length-i-1];
            }
        }

        System.out.println("The digonal sum is "+s);
    }

    public static void search(int arr[][],int k){
        int s=0;
        int l=arr[0].length-1;

        while(s<=arr.length-1 && l>=0){
            if(arr[s][l]==k){
                System.out.println(k+" is present at index "+s+","+l);
                return;
            }
            else if(arr[s][l]>k){
                l--;
            }
            else{
                s++;
            }
        }

        System.out.println(k+" is not present");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the number of rows");
        int n=sc.nextInt();

        System.out.println("Enter the number columns");
        int m=sc.nextInt();

        int arr[][]=new int[n][m];

        System.out.println("Enter the elements of array");
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j]=sc.nextInt();
            }
        }

        print(arr);

        //spiral(arr);

        //digonal_sun(arr);

        System.out.println("Enter the serching element");
        int k=sc.nextInt();

        search(arr, k);

    }
}
