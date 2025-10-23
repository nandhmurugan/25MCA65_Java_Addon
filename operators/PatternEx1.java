package operators;

import java.util.Scanner;


public class PatternEx1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// SQUARE STAR PATTERN  
		System.out.println("Enter the number of rows:");
		int rows = sc.nextInt();
		
		for(int i = 1; i<rows; i++) {
			for(int j=1; j<=rows; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		sc.close();
		}

}
