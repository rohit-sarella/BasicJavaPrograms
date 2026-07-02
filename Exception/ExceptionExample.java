package com.Exception;

public class ExceptionExample {

	public static void main(String[] args) {
		int a=9,b=0,c=0;
		try
		{
			c=a/b;
		}
		catch(ArithmeticException ae)
		{
		System.out.println(ae.toString());
		}
		System.out.println(c);
		System.out.println("program executed");

	}
//	finally {
//		System.out.println("program terminated");
//	}

}
