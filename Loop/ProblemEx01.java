package com.Innovation.Arrays;

public class ProblemEx01 {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5}; //Initializing the value to array
		
		int sum = 0; //Local Variable initialization 
		
		//Iterate using for loop
		for(int i = 0; i<arr.length; i++){
			sum+=arr[i]; //call the value using the index
		}
		
		//Iterating using for each loop
		/*for(int num:arr) {
			sum+=num; //sum = sum+num
		}*/
		
		System.out.println("The sum of array: "+sum);
	}
}
