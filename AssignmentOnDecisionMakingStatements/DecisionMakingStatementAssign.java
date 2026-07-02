package com.AssignmentOnDecisionMakingStatements;

public class DecisionMakingStatementAssign {

	public static void main(String[] args) {
		
		int number = 10;
		
		if(number>0) 
		{
			System.out.println("Enter number: " +number);
			System.out.println("the number is positive");
			System.out.println("");
		}
		
		int age = 20;
		
		if(age>=18)
		{
			System.out.println("the person is eligible to vote");
			System.out.println("");
		}
		else
		{
			System.out.println("the person is not eligible to vote");
		}
		
		int grade = 80;
		
		if(grade >= 90)
		{
			System.out.println("Grade: A");
		}
		else if(grade >= 80)
		{
			System.out.println("Grade: B");
			System.out.println("");
		}
		else if(grade >= 70)
		{
			System.out.println("Grade: C");
		}
		else if(grade >= 60)
		{
			System.out.println("Grade: D");
		}
		else 
		{
			System.out.println("Grade: F");
		}
		
		int n =20;
		
		if(n>0)
		{
			System.out.println("number is positive");
			
			if(n%2==0)
			{
				System.out.println("number is even");
				System.out.println("");
			}
			else
			{
				System.out.println("number is odd");
			}
		}
		else
		{
			System.out.println("number is negative");
		}
		
		int month = 7;
		switch(month)
		{
		case 1:
			System.out.println("January");
			break;
			
		case 2:
			System.out.println("February");
			break;
			
		case 3:
			System.out.println("March");
			break;
			
		case 4:
			System.out.println("April");
			break;
			
		case 5:
			System.out.println("May");
			break;
			
		case 6:
			System.out.println("June");
			break;
			
		case 7:
			System.out.println("July");
			break;
			
		case 8:
			System.out.println("August");
			break;
			
		case 9:
			System.out.println("September");
			break;
			
		case 10:
			System.out.println("October");
			break;
			
		case 11:
			System.out.println("November");
			break;
			
		case 12:
			System.out.println("December");
			break;
			
		default:
			System.out.println("Invalid month");
			
		}

	}

}
