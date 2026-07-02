package com.DataTypes;

public class DoubleVariableExample {
	
	static double doublevariable;

	public static void main(String[] args) {
		System.out.println("Default value of double variable is: "+doublevariable);
		doublevariable=123456789;
		System.out.println("Actual value of double variable is: "+doublevariable);
		System.out.println("size "+Double.SIZE/8+" Byte");
		System.out.println("The minimum value of double variable is: "+Double.MIN_VALUE);
		System.out.println("The maximum value of double variable is: "+Double.MAX_VALUE);

	}

}
