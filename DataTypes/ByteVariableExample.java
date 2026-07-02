package com.DataTypes;

public class ByteVariableExample {
	
	static byte bytevariable;

	public static void main(String[] args) {
		System.out.println("Default value of byte variable is: "+bytevariable);
		bytevariable=60;
		System.out.println("Actual value of byte variable is: "+bytevariable);
		System.out.println("size "+Byte.SIZE/8+" Byte");
		System.out.println("The minimum value of byte variable is: "+Byte.MIN_VALUE);
		System.out.println("The maximum value of byte variable is: "+Byte.MAX_VALUE);

	}

}
