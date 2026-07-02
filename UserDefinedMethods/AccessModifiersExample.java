package com.UserDefinedMethods;

public class AccessModifiersExample {
	
	public void addition()
	{
		int a=10, b=20, c=a+b;
		System.out.println("The value of c after addition is: "+c);
	}
	public void substraction()
	{
		int a=10, b=20, c=a-b;
		System.out.println("The value of c after substraction is: "+c);
	}

	public static void main(String[] args) {
		AccessModifiersExample a=new AccessModifiersExample();
		a.addition();
		a.substraction();
		a.multiplication();
		a.division();
		
	}
		
		public void multiplication()
		{
			int a=10, b=20, c=a*b;
			System.out.println("The value of c after multiplication is: "+c);
		}
		public void division()
		{
			int a=10, b=20, c=a/b;
			System.out.println("The value of c after division is: "+c);
		}


}
