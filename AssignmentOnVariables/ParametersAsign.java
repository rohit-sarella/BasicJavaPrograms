package com.AssignmentOnVariables;

public class ParametersAsign {

	public static void main(String[] args) {
		
		Institute("Testing", "Manual Testing");
		Institute("Java", "Core Java");
		Institute("Automation", "Selenium");
		Institute("Testing", "Manual Testing");

	}
	
	public static void Institute(String firstname, String lastname)
	{
		System.out.println("The first name is: "+ firstname + ", the last name is: "+ lastname);
	}

}
