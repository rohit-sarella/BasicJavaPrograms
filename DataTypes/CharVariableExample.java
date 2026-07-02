package com.DataTypes;

public class CharVariableExample {
	
	static char charvariable;

	public static void main(String[] args) {
		System.out.println("Default value of char variable is: "+charvariable);
		charvariable='A';
		System.out.println("Actual value of char variable is: "+charvariable);
		System.out.println("size "+Character.SIZE/8+" Byte");
		System.out.println("The minimum value of char variable is: "+(int) Character.MIN_VALUE);
		System.out.println("The maximum value of char variable is: "+(int) Character.MAX_VALUE);

	}

}
