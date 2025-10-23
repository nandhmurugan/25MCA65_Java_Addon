package operators;

import java.util.Scanner;

public class FindMax {
	/**
   1. Find maximum of 2, 3, and 4 numbers using ternary operator
   Write a program to determine the maximum among 2, 3, and 4     integers using ternary operator.*
   Sample Input: 5 8 3 10
   Sample Output: Maximum: 10
   
   Problem Flow:
	1.Finding the maximum of 2digits,3digits and 4digits integers using ternary operator instead of if-else operator
	2.If input is 2numbers then a and b
				  3numbers then a , b , c
				  4numbers then a , b , c , d
				  
	3.The ternary operator condition is:
		(condition) ? value_if_true : value_if_false;

	 */

	public static void main(String[] args) {
//		sc is the scanner object
   Scanner sc = new Scanner(System.in);
   
//   Step1: To input the values
   System.out.println("Enter the four integers:");
   int a = sc.nextInt();
   int b = sc.nextInt();
   int c = sc.nextInt();
   int d = sc.nextInt();
 
//Step2: Maximum between 2 numbers
   int max2 = (a>b) ? a : b;

//Step3: Maximum between 3 numbers
   int max3 = (max2>c) ? max2 : c;

//Step4: Maximum between 4 numbers
   int max4 = (max3>d) ? max3 : d;
   
   
//   Step 5: Print Output
   System.out.println("Enter the maximum:"+ max4);
   
//   closing the sc object
   sc.close();   

	}

}
