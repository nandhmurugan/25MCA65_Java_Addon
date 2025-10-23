package operators;

import java.util.Scanner;

//Printing heart shape star with input=6
public class PatterEx19 {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the size for heart shape(6 to 12):");

	int rows = sc.nextInt();
	
	//upper part of the heart
	for( int i = rows/2; i<=rows; i+=2) {
		for (int j = 1;j<rows-i; j+=2) {
			System.out.print("  "); //double space
		}
		for(int j = 1;j<=i; j++) {
			System.out.print("* ");
		}
		for(int j = 1;j<=rows-i; j++) {
			System.out.print("  ");
		}
		for(int j = 1; j<=i ; j++) {
			System.out.print("* ");
		}
		System.out.println();
	
	}
	
	//lower part of the heart using inverted triangle
	for (int i = rows; i>=1; i--) {
		for (int j =i; j<rows; j++){
			System.out.print("  ");
		}
		for(int k = 1;k<=2*i-1; k++) {
			System.out.print("* ");
		}
		System.out.println();
	}
   sc.close();
   }
}