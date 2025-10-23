package operators;

import java.util.Scanner;

public class ExamplePattern13 {
	
	
//Pascal Triangle
// Formula: number= number*(i-k)/(k+1);-->Used in code
	
	
	// Binomial Formula:
	//C(n-k)=(n k) = n!/k!(n-k)!
	
	//Recursive Formula:
//C(n,k) = C(n-1,k-1)+C(n-1,k)
	
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter the number of rows:");
	int rows = sc.nextInt();
	
	for(int i = 0; i<rows; i++) {
		
		int number = 1;

		
	for(int j = 0; j<rows-i; j++) {
		System.out.print(" ");
	}
	for (int k = 0; k<=i; k++) {
		System.out.print(number+" ");
		number = number*(i-k)/(k+1);
	}
	System.out.println();
	}
	sc.close();
	
	}
}

