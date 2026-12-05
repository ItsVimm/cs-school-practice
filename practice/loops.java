//23.11.2026, tue (practice)

import java.util.Scanner;

public class loops {


    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Pick a triangle; 1 - normal, 2 - upside down, 3 - flipped");
        int method = input.nextInt();
        switch(method) {
            case 1: triangle1(); break;
            case 2: triangle2(); break;
            case 3: triangle3(); break;
            default: System.out.println("invalid choice");
        }
        input.close();
    }
    
    public static void triangle1() {
        //  *
        //  **
        //  ***
        //  ****
        //  *****

        Scanner input = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = input.nextInt();

        for(int i=1; i<=n; i++)  {
            for(int j=1; j<=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        input.close();

    }


        public static void triangle2() {

        //*****
        //****
        //***
        //**
        //*

        Scanner input = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = input.nextInt();

        for(int i=1; i<=n; i++)  {
            for(int j=1; j<=(n-i+1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        input.close();


    }


        public static void triangle3() {
        //    *
        //   **
        //  ***
        // ****
        //*****

        Scanner input = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = input.nextInt();

        for(int i=1; i<=n; i++)  {
            for(int j=1; j<=n; j++) {
                if(j<=(n-i))
                    System.out.print(" ");
                else
                    System.out.print("*");
            }
            System.out.println();
        }
        input.close();
    }
}
