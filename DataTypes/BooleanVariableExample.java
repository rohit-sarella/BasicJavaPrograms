package com.DataTypes;

public class BooleanVariableExample {
	
	static boolean booleanvariable;

	public static void main(String[] args) {
		System.out.println("Default value of boolean variable is: "+booleanvariable);
		booleanvariable=true;
		int size=1;  // JVM Dependent commonly 1 byte
		System.out.println("Actual value of boolean variable is: "+booleanvariable);
		System.out.println("size "+size+" Byte");
		System.out.println("The minimum value of boolean variable is: false");
		System.out.println("The maximum value of boolean variable is: true");

	}

}
