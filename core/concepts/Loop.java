//package core.concepts;
//
//public class Loop {
//	
//
//	public static void main(String[] args) {
//		
//		/**
//		 * Looping:
//		 * 	1. Entry Check
//		 * 		for()
//		 * 		while()
//		 *  2. Exit Check
//		 *  	do while()
//		 *  3. break, continue
//		 *  4. foreach()
//		 *  
//		 *  initialization, condition-checking, inc/dec
//		 */
//		
//		// 1. for Loop
//		// 2. Nested for Loop
//		
//		// Array Declaration
//		//int[] mark; 
//		
//		/*
//		// Reserve Memory
//		mark = new int[5]; 
//		
//		// Value Initialization
//		mark[0] = 100; 
//		mark[1] = 20; 
//		mark[2] = 30; 
//		mark[3] = 40; 
//		mark[4] = 50;
//		// mark[5] = 60;
//		*/
//		
//		mark = new int[] {
//				1000, 20, 3, 4010, 100, 60, 10, 25, 99, -1
//		};
//		
//		// Access the array value
//		System.out.println("Normal For Loop");
//		for(int i = 0; i < mark.length; i++) {
//			System.out.println("Mark[" + i + "]:" + mark[i]);
//		}
//		
//		// Using ForEach() Loop
//		/*
//		System.out.println("Advance For Loop");
//		for(int i: mark) {
//			System.out.println(i);
//		}
//		*/
//		
//		int min = mark[0];
//		int max = mark[0];
//		
//		// Find the Minimum Maximum Value
//		for(int i = 0; i < mark.length; i++) {
//			// System.out.println(mark[i]);
//			
//			// Find the minimum
//			if(mark[i]<min) {
//				min = mark[i];
//			}
//			// Find the maximum
//			if(mark[i]>max) {
//				max = mark[i];
//			}
//		}
//		System.out.println("Minimum: " + min);
//		System.out.println("Maximum: " + max);
//	}
//
//}