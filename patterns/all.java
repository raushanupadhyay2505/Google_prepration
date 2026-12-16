package patterns;

import java.util.Scanner;

public class all {
    public static void star(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void inverted_star(int n){
        for(int i=1;i<=n;i++){
            for(int j=n;j>=i;j--){
                System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void half_pyramid(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void character_p(int n){
        char a='A';

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(a+" ");
                a++;
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void hollow_rectangle(int n,int m){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(i==1 || i==n || j==1 || j==m){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void inerted_rotated_triangle(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void inverted_half_pyramid(int n){
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void floyd_triangle(int n){
        int k=1;

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(k+" ");
                k++;
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void zero_one(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1 ");
                }
                else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void butterFly(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("# ");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print("  ");
            }

            for(int j=1;j<=i;j++){
                System.out.print("# ");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("# ");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print("  ");
            }

            for(int j=1;j<=i;j++){
                System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void rombus(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=n;j++){
                System.out.print("# ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void hollow_rombus(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=n;j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print("# ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void dimond(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }

            for(int j=1;j<=2*i-1;j++){
                System.out.print("# ");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }

            for(int j=1;j<=2*i-1;j++){
                System.out.print(" #");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void number_pyramid(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("  "+i+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void palindromic(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j+" ");
            }
            for(int j=2;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }

        
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the number of rows");
        int n=sc.nextInt();

        // System.out.println("Enter the number of columns");
        // int m=sc.nextInt();

        star(n);
        inverted_star(n);
        half_pyramid(n);
        character_p(n);
       // hollow_rectangle(n, m);
       inerted_rotated_triangle(n);
       inverted_half_pyramid(n);
       floyd_triangle(n);
       zero_one(n);
       butterFly(n);
       rombus(n);
       hollow_rombus(n);
       dimond(n);
       number_pyramid(n);
       palindromic(n);
    }
}
