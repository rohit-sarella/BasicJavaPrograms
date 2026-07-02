package com.DataTypes;

public class LongVariableExample {
	
	static long longvariable;

	public static void main(String[] args) {
		System.out.println("Default value of long variable is: "+longvariable);
		longvariable=987654321;
		System.out.println("Actual value of long variable is: "+longvariable);
		System.out.println("size "+Long.SIZE/8+" Byte");
		System.out.println("The minimum value of long variable is: "+Long.MIN_VALUE);
		System.out.println("The maximum value of long variable is: "+Long.MAX_VALUE);

	}

}
