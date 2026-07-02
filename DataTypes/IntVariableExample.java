package com.DataTypes;

public class IntVariableExample {
	
	static int intvariable;

	public static void main(String[] args) {
		System.out.println("Default value of int variable is: "+intvariable);
		intvariable=90;
		System.out.println("Actual value of int variable is: "+intvariable);
		System.out.println("size "+Integer.SIZE/8+" Byte");
		System.out.println("The minimum value of int variable is: "+Integer.MIN_VALUE);
		System.out.println("The maximum value of int variable is: "+Integer.MAX_VALUE);

	}

}
