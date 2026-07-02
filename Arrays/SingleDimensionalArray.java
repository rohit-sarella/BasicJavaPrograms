package com.Arrays;

public class SingleDimensionalArray {

	public static void main(String[] args) {
		
		int array1[]=new int[4];
		array1[0]=20;
		array1[1]=40;
		array1[2]=60;
		array1[3]=80;
		
		System.out.println(array1[0]);
		System.out.println(array1[1]);
		System.out.println(array1[2]);
		System.out.println(array1[3]);
		System.out.println();
		
		int array2[]=new int[5];
		array2[0]=10;
		array2[1]=20;
		array2[2]=30;
		array2[3]=40;
		array2[4]=50;
		
		for(int i=0;i<5;i++)
		{
			System.out.println(array2[i]);
		}
		System.out.println();
	}

}
