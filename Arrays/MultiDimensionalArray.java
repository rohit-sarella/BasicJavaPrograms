package com.Arrays;

public class MultiDimensionalArray {

	public static void main(String[] args) {
		
		String array[][]=new String[2][2]; //0,1 - 00,01,10,11
		array[0][0]="Hyderabad";
		array[0][1]="Ameerpet";
		array[1][0]="Livetech";
		array[1][1]="Testing Tools";
		
		System.out.println(array[0][0]);
		System.out.println(array[0][1]);
		System.out.println(array[1][0]);
		System.out.println(array[1][1]);
		System.out.println();
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.println(array[i][j]);
			}
		}

	}

}
