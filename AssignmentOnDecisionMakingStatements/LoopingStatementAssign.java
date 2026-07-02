package com.AssignmentOnDecisionMakingStatements;

public class LoopingStatementAssign {

	public static void main(String[] args) {
		
		for(int i=2;i<=10;i=i+2)
		{
			System.out.println(i);
		}
		System.out.println("");
		
		int j=5;
		while(j>=1)
		{
			System.out.println(j);
			--j;
		}
		System.out.println("");
		
		int k=1;
		do
		{
			System.out.println(k);
			k++;
		}
		while(k<=3);
		System.out.println("");
		
		for(int star=1;star<=5;star++)
		{
			for(int pattern=1;pattern<=star;pattern++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}
