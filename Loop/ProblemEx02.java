package com.Innovation.Arrays;

public class ProblemEx02 {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		
		int product = 1;
		
		//Iterate using for loop
		for(int i = 0; i<arr.length; i++) {
			product*=arr[i];
		}
		
		//Iterate using for each loop
		/*for(int num: arr) {
			product*=num;
		}*/
		
		System.out.println("The product of arrays: "+product);
	}
}
