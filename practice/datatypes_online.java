//06.12.2026, sun
// 14.12.2026, mon
//
import java.util.Scanner;

public class datatypes_online {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Pick option: 1. change_order | 2. four_digits | 3. six_digit | 4. degree_calc");
        int choice = input.nextInt();
        switch (choice) {
            case 1: change_order(input); break;
            case 2: four_digits(input); break; //yeah that's supposed to be the name, idk why
            case 3: six_digit(input); break;
            case 4: degree_calc(input); break;
            default: System.out.println("Invalid choice");
        }
        input.close();
    }

    public static void change_order(Scanner input) {
        System.out.println("Input number:");
        int original = input.nextInt(), flipped = 0, counter = 0;

        while (original > 0) {
            flipped = (flipped*10)+(original%10);
            original /= 10;
            counter += 1;
        }
        System.out.println("flipped number:" + flipped);
        input.close();
        if (counter==0) {
            System.out.println(counter);
        }
        //so proud of this one
    }

    public static void four_digits(Scanner input) {
        System.out.println("Input number:");
        int original = input.nextInt();

        int n1 = 0, n2 = 0, n3 = 0, n4 = 0;

        n4 = original%10; original /= 10;
        n3 = original%10; original /= 10;
        n2 = original%10; original /= 10;
        n1 = original%10; original /= 10;

        n2 = (n2*n2)%10;
        n3 = (n3*n3)%10;

        int x = (n4*1000 + n2*100 + n3*10 + n1);
        //4231
        System.out.println(x);

        //this is so cool I have superpowers now
    }

    public static void six_digit(Scanner input) {
        System.out.println("Input first 3-digit:");
        int first = input.nextInt();
        System.out.println("Input second 3-digit:");
        int second = input.nextInt();

        int a = 0, b = 0, c = 0, d = 0, e = 0, f = 0;
        //adbecf is the "correct" order

        c = first%10; first /= 10;
        b = first%10; first /= 10;
        a = first%10; first /= 10;

        f = second%10; second /= 10;
        e = second%10; second /= 10;
        d = second%10; second /= 10;

        int x = (a*100000 + d*10000 + b*1000 + e*100 + c*10 + f);
        System.out.println(x);

    }



    static int readInt(Scanner input, String label) {
        System.out.println(label + ": ");
        return input.nextInt();
    }

    public static void degree_calc(Scanner input) {
        int degrees1 = readInt(input, "degrees1");
        int minutes1 = readInt(input, "minutes1");
        int seconds1 = readInt(input, "seconds1");

        int degrees2 = readInt(input, "degrees2");
        int minutes2 = readInt(input, "minutes2");
        int seconds2 = readInt(input, "seconds2");

        int degrees = 0;
        int minutes = 0;

        int seconds = seconds1 + seconds2;
        if (seconds >= 60) {
            seconds -= 60;
            minutes += 1;
        }

        minutes = minutes + minutes1 + minutes2;
        if (minutes >= 60) {
            minutes -= 60;
            degrees += 1;
        }

        degrees = degrees + degrees1 + degrees2;

        System.out.println(degrees + "°" + minutes + "'" + seconds + "\"");
        //this one seems complicated cause I just figured out how to use parameters and args correctly
    }
    /*
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // use `input` or pass `input` to helper methods
        degree_calc(input);
        input.close(); // only after all input reading is finished
    }

    static int readInt(Scanner input, String label) {
        System.out.println(label + ": ");
        return input.nextInt(); // nothing runs after this line
    }
     */
}
