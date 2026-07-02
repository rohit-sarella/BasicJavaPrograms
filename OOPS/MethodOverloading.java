package com.OOPS;

public class MethodOverloading {
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}
	
	public void add(int a, int b, int c)
	{
		System.out.println(a+b+c);
	}
	
	public static void main(String[] args) {
		MethodOverloading obj=new MethodOverloading();
		obj.add(20, 70);
		obj.add(20, 80, 50);
		
	}

}
