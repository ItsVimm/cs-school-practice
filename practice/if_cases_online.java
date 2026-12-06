import java.util.Scanner;

public class if_cases_online {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Pick option: 1. One | 2. Two");
        int choice = input.nextInt();
        switch (choice) {
            case 1: quadrant_checker(); break;
            case 2: secondMethod(); break;
            default: System.out.println("Invalid choice");
        }
        input.close();
    }

    public static void quadrant_checker() {
        double x = -2.5;
        double y = 3.0;

        if (x>0) {
            if (y>0) {
                System.out.println("1. kvadrant");
            }
            else { System.out.println("4. kvadrant");}
        }
        else {
            if (y>0) {
                System.out.println("2. kvadrant");
            }
            else {System.out.println("3. kvadrant");}
        }
    }
    public static void secondMethod() {
        int dan = 3;
        switch (dan) {
            case 1: System.out.println("ponedeljek"); break;
            case 2: System.out.println("torek"); break;
            case 3: System.out.println("sreda"); break;
            case 4: System.out.println("cetrtek"); break;
            case 5: System.out.println("petek"); break;
            case 6: System.out.println("sobota"); break;
            case 7: System.out.println("nedelja"); break;
            default:System.out.println("napaka");
        }
    }
}
