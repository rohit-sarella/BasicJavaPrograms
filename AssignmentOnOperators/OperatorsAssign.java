package com.AssignmentOnOperators;

public class OperatorsAssign {

	public static void main(String[] args) {
		
		int a = 30, b = 40;
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		int c = 25;
		
		System.out.println(c);
		System.out.println(++c);
		System.out.println(c++);
		System.out.println(c);
		
		int d = 25;
		
		System.out.println(d);
		System.out.println(--d);
		System.out.println(d--);
		System.out.println(d);
		
		int A = 35, B = 80;
		
		System.out.println(A==B);
		System.out.println(A!=B);
		System.out.println(A>B);
		System.out.println(A<B);
		System.out.println(A>=B);
		System.out.println(A<=B);
		
		int i = 10, j = 15;
		
		System.out.println((i>j)&&(i<j));
		System.out.println((i<j)&&(j>i));
		System.out.println((i>j)||(i<j));
		System.out.println((i>j)||(j<i));
		System.out.println(i!=j);
		
		int k = 10, l = 5;
		
		System.out.println(k+=l);
		System.out.println(k-=l);
		System.out.println(k*=l);
		System.out.println(k/=l);
		System.out.println(k%=l);

	}

}
