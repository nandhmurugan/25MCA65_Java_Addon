package core.concepts;

import java.util.Scanner;

public class Variables {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		//memory reservation
		byte a;
		short b;
		int c;
		long d;
		float e;
		double f;
		char g;
		boolean h;
		
		
		
		//getting input from user
		System.out.println("Enter Byte input:");
		a = in.nextByte();
		System.out.println("Enter short input:");
		b = in.nextShort();
		System.out.println("Enter int input:");
		c = in.nextInt();
        System.out.println("Enter long input:");
        d = in.nextLong();
        System.out.println("Enter float input:");
        e = in.nextFloat();
        System.out.println("Enter double input:");
        f = in.nextDouble();
        System.out.println("Enter char input:");
        g = in.next().charAt(0);
        System.out.println("Enter Boolean input:");
        h = in.nextBoolean();
        System.out.println("Enter the String");
        in.nextLine();
        String i = in.nextLine();
        
        //print the output
        
        System.out.println("byte representation:"+a);
		System.out.println("short representation:"+b);
		System.out.println("int representation:"+c);
		System.out.println("long representation:"+d);
		System.out.println("float representation:"+e);
		System.out.println("double representation:"+f);
		System.out.println("char representation:"+g);
		System.out.println("boolean representation:"+h);
		System.out.println("String representation:"+i);
////		




		
	}

}