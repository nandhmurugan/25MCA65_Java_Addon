package Array;

import java.util.Scanner;

public class OneDimensionalArrauUDEx {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);//Scanner class object
		
		System.out.print("Enter the size of 1D Array: ");
		int size = sc.nextInt();//Scanner class method//size=5
		
		int[] arr = new int[size];//new keyword is Array object
		
		 System.out.println("\nEnter the elements for 1D Array: ");
	        for (int i = 0; i < size; i++) {
	            System.out.print("Element " + (i + 1) + ": ");
	            arr[i] = sc.nextInt();
	        }
	/***
	 * index from 0 to 4
	 * 
	 * Element 1:25
	 * arr[0]=25
	 * 
	 * Element 2:39
	 * arr[1]=39
	 * 
	 * Element 3:50
	 * arr[2]=50
	 * 
	 * Element 4:73
	 * arr[4]=73
	 * 
	 * Element 5:85
	 * arr[5]=85
	 */
	
	        System.out.println("\nThe elements in the array are:");
	        for (int i = 0; i < size; i++) {
	            System.out.print(arr[i] + " ");
	        }
	/**
	 * Output:
	 * 25 39 50 73 84
	 */
     sc.close();
}
}
