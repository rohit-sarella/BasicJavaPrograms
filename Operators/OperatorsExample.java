package com.Operators;

public class OperatorsExample {

	public static void main(String[] args) {
		
		// Arithmetic Operator
		int a=20;
		int b=30;
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		//Unary Operator
		System.out.println(a);
		System.out.println(++a);
		System.out.println(a++);
		System.out.println(a);
		
		System.out.println(b);
		System.out.println(--b);
		System.out.println(b--);
		System.out.println(b);
		
		//Relational Operator
		int c=50;
		int d=30;
		int e=50;
		System.out.println(c==d);
		System.out.println(c!=d);
		System.out.println(c>d);
		System.out.println(c<d);
		System.out.println(c>=d);
		System.out.println(c<=d);
		
		//Logical Operator
		System.out.println((c>d)&&(e>d));
		System.out.println((c>d)&&(c<d));
		System.out.println((c>d)||(c<d));
		System.out.println((c<d)||(c<e));
		
		//Assignment Operator
		System.out.println(c);
		System.out.println(c+=d);
		System.out.println(c-=d);
		System.out.println(c*=d);
		System.out.println(c/=d);
		System.out.println(c%=d);

	}

}
