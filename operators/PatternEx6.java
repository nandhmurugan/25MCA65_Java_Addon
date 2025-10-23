package operators;

import java.util.Scanner;

public class PatternEx6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int rows = sc.nextInt();

        // Upper half
        for (int i = 1; i <= rows; i++) {
            for (int j = i; j < rows; j++) {
                System.out.print(" "); // spaces
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* "); // stars
            }
            System.out.println();
        }

        // Lower half
        for (int i = rows - 1; i >= 1; i--) {
            for (int j = rows; j > i; j--) {
                System.out.print(" "); // spaces
            }
            for (int k = 1; k <= i; k++) {
                System.out.print("* "); // stars
            }
            System.out.println();
        }

        sc.close();
    }
}
