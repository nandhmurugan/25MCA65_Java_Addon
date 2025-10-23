package com.Innovation.Arrays;

public class ProblemEx03 {

	public static void main(String[] args) {
		int[] arr = {4, 7, 9, 10, 5};
		int search = 50;
		boolean found = false;
		
		for(int num: arr) {
			if(num == search) {
				found = true;
				break;
			}
		}
		
		if(found) {
			System.out.println("Present");
		}else {
			System.out.println("Not Present");
		}
	}
}
