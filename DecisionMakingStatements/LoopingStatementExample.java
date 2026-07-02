package com.DecisionMakingStatements;

public class LoopingStatementExample {

	public static void main(String[] args) {
		
		//for loop
		for(int i=0;i<=10;i++)
		{
			System.out.println(i);
		}
		
		for(int a=1;a<=5;a=a+2) 
		{
			
			System.out.println(a); //println()
		
		}
		
		for(int k=0;k<=10;k=k+3) 
		{
			System.out.print(k);  //print()
			System.out.println("");
		}
		
		for(int j=2;j<=3;j++) 
		{
			System.out.println(j);
		}
		
		//while loop
		
		int b=0;
		while(b<=10)
		{
			System.out.println(b);
			++b;
		}
		
		//do while loop
		
		int c=0;
		do {
			System.out.println(c);
			++c;
		}
		while(c>=10);  //if condition false atleast one time it will be executed
		
		//nested for loop
		for(int week=1; week<=2; week++)
		{
			System.out.println("week "+week);
			for(int day=1;day<=7;day++)
			{
				System.out.println("day "+day);
			}
		}

	}

}
