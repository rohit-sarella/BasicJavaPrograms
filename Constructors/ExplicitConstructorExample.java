package com.Constructors;

public class ExplicitConstructorExample {

	public int i;
	public static void main(String[] args) {
		ExplicitConstructorExample e=new ExplicitConstructorExample();
		System.out.println(e.i);

	}
	
	public ExplicitConstructorExample()
	{
		i=20;
		System.out.println("The value of i: "+i);
	}
	
	
//		ExplicitConstructorExample e=new ExplicitConstructorExample(30);
//	public ExplicitConstructorExample()
//	{
//		i=a;
//		System.out.println("The value of a: "+a);
//	}

}
