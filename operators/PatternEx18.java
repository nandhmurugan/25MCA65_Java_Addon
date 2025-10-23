package operators;

import java.util.Scanner;

public class PatternEx18 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows:");
        
        int rows = sc.nextInt();

        // Upper half
        for (int i = 1; i <= rows; i++) {
            // left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // middle spaces
            for (int j = 1; j <= 2 * (rows - i); j++) {
                System.out.print("  "); // two spaces for alignment
            }
            // right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // Lower half
        for (int i = rows - 1; i >= 1; i--) {
            // left stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            // middle spaces
            for (int j = 1; j <= 2 * (rows - i); j++) {
                System.out.print("  ");
            }
            // right stars
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}

//
