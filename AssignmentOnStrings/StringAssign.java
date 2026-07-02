package com.AssignmentOnStrings;

import java.util.Arrays;

public class StringAssign {

	public static void main(String[] args) {
		
		String s1 = "Testing Tools";
		
		System.out.println(s1.length());
		
		String s2 = "  Testing Tools   ";
		
		System.out.println(s2.trim());
		
		String s3 = "Testing Tools";
		
		System.out.println(s3.toLowerCase());
		System.out.println(s3.toUpperCase());
		
		System.out.println(s3.startsWith("Tes"));
		System.out.println(s3.endsWith("he"));
		
		System.out.println(s3.indexOf("T"));
		System.out.println(s3.lastIndexOf("T"));
		
		System.out.println(s3.charAt(5));
		
		System.out.println(s3.replace("s", "k"));
		
		System.out.println(s3.contains("G"));
		System.out.println(s3.contains("g"));
		
		String s4 = "Tes@tin@g To@ols";
		System.out.println(s4.split("\\@"));
		System.out.println(Arrays.toString(s4.split("\\@")));
		
		System.out.println(s3.substring(0,5));
		System.out.println(s3.substring(8));
		
		System.out.println(s3.replaceAll("Testing Tools", "Manual Testing"));

	}

}
