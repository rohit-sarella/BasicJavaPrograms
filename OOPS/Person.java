package com.OOPS;

public class Person {
	int age=25;
	String name="Livetech";
	
	public void talk()
	{
		System.out.println("My name is: "+name);
		System.out.println("My age is: "+age);
	}

	public static void main(String[] args) {
		
		Person p=new Person();
		p.talk();
		

	}

}
