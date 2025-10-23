package com.Innovation.Arrays;

public class ProblemEx07 {

	public static void main(String[] args) {
		int[] arr = {1, 2, 2, 3, 4, 2, 5}; //0 to 6
		int element = 2;
		int count = 0;
		
		for(int i = 0; i<arr.length; i++) { //0 to 6
			if(arr[i] == element) { //arr[0]
				count++;
			}
		}
		System.out.println("Count Occurance of element 2 is: "+count);
	}
}
