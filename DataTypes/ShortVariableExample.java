package com.DataTypes;

public class ShortVariableExample {
	
	static short shortvariable;

	public static void main(String[] args) {
		System.out.println("Default value of short variable is: "+shortvariable);
		shortvariable=2000;
		System.out.println("Actual value of short variable is: "+shortvariable);
		System.out.println("size "+Short.SIZE/8+" Byte");
		System.out.println("The minimum value of short variable is: "+Short.MIN_VALUE);
		System.out.println("The maximum value of short variable is: "+Short.MAX_VALUE);

	}

}
