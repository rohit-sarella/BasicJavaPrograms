package com.DecisionMakingStatements;

public class DecisionMakingStatementExample {

	public static void main(String[] args) {
		
		int a=20, b=10, c=15;
		
		//if statement
		if(a<b)
		{
			System.out.println("a is less than b");
		}
		
		//else if statement
		else if(b>c)  {
			System.out.println("b is greater than c");
		}
		
		//else statement
		else {
			System.out.println("a is greater than b and c");
		}
		
		//if else if statement
		if((a>b)&&(c>b)) {
			
			System.out.println("a is greater than b and c is greater than b");
		}
		
		else if((a<b)||(c<b)) {
			
			System.out.println("a is less than b and c is less than b");
		}
		
		else {
			
			System.out.println("a is greater tha both b and c");
		}
		
		//nested if
		
		if(a>b) {
			
			System.out.println("Manual");
			
			if(c>b) {
				
				System.out.println("Automation");
			}
		}
		
		//switch case statement
		
		int weekday=4;
		switch(weekday)
		{
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
			
		default:
			System.out.println("The above day is invaled");
		}
		
		

	}

}
