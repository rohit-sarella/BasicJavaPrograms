package com.Strings;

import java.util.Arrays;

public class StringComparisionExample {

	public static void main(String[] args) {
		
		String s1="Livetech";
		System.out.println(s1);
		
		String s2="Livetech123@gmail.com";
		System.out.println(s2);
		System.out.println(s1+s2);
		
		String s3="Hello";
		String s4=new String("Hello");
		String s5="Hello";
		String s6=new String("Hello");
		
		System.out.println(s3==s4); //false
		System.out.println(s3==s5); //true
		System.out.println(s3==s6); //false
		
		//equals
		System.out.println(s3.equals(s4));
		System.out.println(s3.equals(s5));
		System.out.println(s3.equals(s6));
		
		String s7="HELLO WORLD";
		String s8="hello world";
		
		//equalsIgnoreCase()
		System.out.println(s7.equalsIgnoreCase(s8));
		
		//contains
		System.out.println(s7.contains("H"));
		System.out.println(s7.contains("h"));
		
		//startsWith()
		System.out.println(s1.startsWith("L"));
		System.out.println(s1.startsWith("M"));
		
		//endsWith()
		System.out.println(s7.endsWith("D"));
		System.out.println(s7.endsWith("W"));
		
		//length()
		System.out.println(s1.length());
		System.out.println(s2.length());
		
		//trim()
		String s9="  Livetech Institute  ";
		System.out.println(s9.length());
		System.out.println(s9.trim());
		System.out.println(s9.trim().length());
		
		//toLowerCase()
		System.out.println(s7.toLowerCase());
		System.out.println(s2.toLowerCase());
		
		//toUpperCase()
		System.out.println(s7.toUpperCase());
		System.out.println(s2.toUpperCase());
		
		//indexOf()
		System.out.println(s8.indexOf("l"));
		
		//lastIndexOf()
		System.out.println(s8.lastIndexOf("l"));
		
		//substring
		System.out.println(s8.substring(3));
		System.out.println(s8.substring(5));
		
		//charAt
		System.out.println(s9.charAt(5));
		System.out.println(s9.charAt(3));
		
		//split
		String s10="Th@is i@s my c@lass";
		System.out.println(s10.split("\\@"));
		System.out.println(Arrays.toString(s10.split("\\@")));
		
		//replace()
		System.out.println(s10.replace("s", "n"));
		
		//replaceAll()
		System.out.println(s10.replaceAll("Th@is i@s my c@lass", "my class"));

	}

}
