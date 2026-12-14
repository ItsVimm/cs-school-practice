//14.12.2026
// this is basically just one of four problems our prof. asked
// us to try solve so he can see who'd be suitable for a competition (afaik at least).

import java.util.Scanner;

public class competition_tryouts {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("input number:");
        int original = input.nextInt();


        if (original==0) {
            System.out.println("error: too small input");
            return; //ends the whole thing right there right then
        }




    }
	static int stepone(int original) {
        int mul = original;
        int result = 1;
	    while (mul > 0) { //whole first part
            if (mul % 10 != 0) {
                result *= mul%10;
            }
            mul /= 10;
        }
        result += original;
	    return result;
	}
}
