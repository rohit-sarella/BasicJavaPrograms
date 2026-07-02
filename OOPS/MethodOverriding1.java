package com.OOPS;

public class MethodOverriding1 {
	
	public void add(int a, int b)
	{
		System.out.println(a+b);
	}

	public static void main(String[] args) {
		MethodOverriding1 obj=new MethodOverriding1();
		obj.add(40, 60);
		MethodOverriding obj1=new MethodOverriding();
		obj1.add(30, 10);
		

	}

}
