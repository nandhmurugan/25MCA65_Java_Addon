package JavaBT;

import java.util.Scanner;

public class FindLargest {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	
	//Step1: To input the values
System.out.println("Enter the three numbers:");
 int a = sc.nextInt();
 int b = sc.nextInt();
 int c = sc.nextInt();
 
//Step2: Maximum between 2 numbers
int max2 = (a>b) ? a : b;

//Step3: Maximum between 3 numbers
int max3 = (max2>c) ? max2 : c;


//Step 4: Print Output
System.out.println("Enter the largest number:"+ max3);

//closing the sc object
sc.close();   

}

}
