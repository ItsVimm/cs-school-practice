//05.12.2026, sat
// this file is for the practice I'm doing using the online practice exams our school has for us to study with (test on monday)


import java.util.Scanner;


public class algorithms_online {
    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        System.out.println("Pick method: 1 one | 2 two | 3 three | 4 four | 5 highest_number");
        int method = input.nextInt();
        switch(method) {
            case 1: one(); break;
            case 2: two(); break;
            case 3: three(); break;
            case 4: four(); break;
            case 5: five(); break;
            default: System.out.println("invalid choice");
        }
        input.close();
        System.out.println("|finished|");
    }
        public static void one() {
            int a = 17;
            int b = 5;
            int d = (a/b);
            int c = (a%b);
            System.out.println(d + " " + c);
            //yes, this is a real thing we have to do as practice (stupidly easy)
    }
        public static void two() {
            int s = 0;
            int i = 1;
            while (i <= 4) {
                s = s+i*i;
                i = i+1;
            }
            System.out.println(s);
        }

    public static void three() {
        double x = 1.5;
        int y = 1;
        int i = 0;
        while (x >= 1) {
            y++;
            i += 2*y;
            x -= 0.5;
        }
        System.out.println(i + " " + y);
    }

    public static void four() {
        int s = 0;
        int i = 1;
        while (i <= 10) {
            if (i % 2 == 0) {
                s = s+i;
            }
            i = i+1;
        }
        System.out.println(s);
    }

    public static void five() {
        Scanner input = new Scanner(System.in);
        System.out.println("input 1st number");
        int a = input.nextInt();
        System.out.println("input 2nd number");
        int b = input.nextInt();
        System.out.println("input 3rd number");
        int c = input.nextInt();
        input.close();

        if (a>b) {
            if (a>c) {
                System.out.println(a +" is the biggest");
            }
        }
        if (b>a) {
            if (b>c) {
                System.out.println(b +" is the biggest");
            }
        }
        if (c>a) {
            if (c>b) {
                System.out.println(c +" is the biggest");
            }
        }
        if (a==b && a>c) {
            System.out.println("a and b are the biggest (" + a + "," + b + ")");
        }
        if (a==c && a>b) {
            System.out.println("a and c are the biggest (" + a + "," + c + ")");
        }
        if (b==c && b>a) {
            System.out.println("b and c are the biggest (" + b + "," + c + ")");
        }
        if (a==b && b==c) {
            System.out.println("all numbers are the same (" + a + "," + b + "," + c +")");
        }
    }
}
