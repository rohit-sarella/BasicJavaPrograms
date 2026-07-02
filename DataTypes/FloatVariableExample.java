package com.DataTypes;

public class FloatVariableExample {
	
	static float floatvariable;

	public static void main(String[] args) {
		System.out.println("Default value of float variable is: "+floatvariable);
		floatvariable=12.5f;
		System.out.println("Actual value of float variable is: "+floatvariable);
		System.out.println("size "+Float.SIZE/8+" Byte");
		System.out.println("The minimum value of float variable is: "+Float.MIN_VALUE);
		System.out.println("The maximum value of float variable is: "+Float.MAX_VALUE);

	}

}
