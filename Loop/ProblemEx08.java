package com.Innovation.Arrays;

public class ProblemEx08 {

	public static void main(String[] args) {
		int[] arr = {7, 1, 5, 3, 9, 2};
		int min1 = Integer.MAX_VALUE;
		int min2 = Integer.MAX_VALUE;
		
		/**
		 * wrapper class
		 * Autoboxing
		 * -->Converting primitive to object
		 * 
		 * int-->Integer
		 * char-->Chararcter
		 * float-->Float
		 * double-->Double
		 * long-->Long
		 * short-->Short
		 * boolean-->Boolean
		 * byte-->Byte
		 * 
		 * Unboxing
		 * Converting object to primitive
		 */
		//213674
		//7, 1, 5, 3, 9, 2 
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] < min1) { // 5<1
				min2 = min1;  //min2=7
				min1 = arr[i];//min1 = 1
			}else if(arr[i] < min2 && arr[i] != min1) { //5<7 5 !=7
				min2 = arr[i]; //min2=5
			}
		}
		System.out.println("Second smallest number: "+min2);
	}
}
