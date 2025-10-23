package operators;

import java.util.Scanner;

public class CheckPositiveNegative {
/***
2. Check if a given integer is positive or negative
   Write a program to check whether the given integer is positive, negative, or zero.*
   Sample Input: -12
   Sample Output: Negative

 Program flow:
 1.Getting the integer input from the user
 2.Check whether the give input is positive or negative
 3.Print If less than 0 then negative
   If greater than 0 then positive
   If 0 is the value then zero
   
   3.Input --> condition check --> output
 */

	public static void main(String[] args) {
		
//		Step1: Getting Input
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the integer:"); 
		int num= sc.nextInt();

//		Step2: Condition check
		if(num>0) {
			System.out.println("Positive");
		}
		else if (num<0) {
			System.out.println("Negative");
		}
		else {
			System.out.println("Zero");
		}
//		Step3: Closing scanner
		sc.close();
}
}



