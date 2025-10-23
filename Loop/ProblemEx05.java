package com.Innovation.Arrays;

public class ProblemEx05 {

	public static void main(String[] args) {
		int[] arr = {15, 2, 7, 20, 9};
		
		int max = arr[0]; //15
		
		for(int i = 1; i<arr.length; i++) { 
			if(arr[i]>max) {
				max = arr[i];
			}
		}
		System.out.println("Largest element: "+max);
	}
}
