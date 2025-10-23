package operators;

import java.util.Scanner;

public class SwapNumbers {
/***
4. Swap two numbers using a temporary variable
   Write a program to swap two integers using a temporary variable.*
   Sample Input: a = 5, b = 10
   Sample Output: a = 10, b = 5

Problem Flow:
1.Getting the input value of a and b
2.Then using a temp(temporary variable) to store the value of a-->temp,then b value--> a ,then temp value--> a
3.Then printing the values of a and b

 */
	public static void main(String[] args) {
	
		//Step1: Creating the scanner object
		Scanner sc= new Scanner(System.in);
		
		//Step2: Getting the input from users
		System.out.println("Enter the value of (a):");
		int a = sc.nextInt();
		System.out.println("Enter the value of (b):");
		int b = sc.nextInt();
		
		//Step3: Swap using temporary variables
		int temp=a;
		a=b;
		b=temp;
		
		//Step4: Printing the values directly after swapping the values
		System.out.println("After swapping the value of a="+ a +", b="+b);
		
		//Step5: Closing the scanner object
		sc.close();
		

	}

}
