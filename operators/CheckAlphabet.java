package operators;

import java.util.Scanner;

public class CheckAlphabet {
/***
3. Check if a character is an alphabet or not
   Write a program to check whether the given character is an alphabet.*
   Sample Input: A
   Sample Output: Alphabet

Program Flow:
1.Getting the input single character
2.Condition checking--> if the character is between A-Z or a-z then It's an Alphabet

3.Input → Range check (A–Z or a–z) → Output
 */

	public static void main(String[] args) {
		
//		Step1:Getting Input
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the character:");
		char ch = sc.next().charAt(0);//character is the String method of sc object
		
//		Step2:Condition check
		
		// Character is in between A-Z or a-z
		if((ch >='A') && (ch <='Z')||(ch >='a') && (ch <='z')) {
		System.out.println("Alphabet");
		}
		else {
			System.out.println("It is not an Alphabet");
		}
		
// 3.Closing the scanner object
		sc.close();
	}
}
