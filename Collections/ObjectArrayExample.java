package com.Collections;

public class ObjectArrayExample {

	public static void main(String[] args) {
		// Object array name []=new Object[size];
		
		Object array1[]=new Object[4];
		array1[0]=20;
		array1[1]=49.3;
		array1[2]='L';
		array1[3]="Testing";
		
		for(int i=0;i<array1.length;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("");
		
		for(int i=0;i<4;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("");
		
		for(int i=0;i<=3;i++)
		{
			System.out.println(array1[i]);
		}
		System.out.println("");
		
		for(Object index:array1)
		{
			System.out.println(index);
		}

	}

}
