package com.BasicJavaProgram;

public class Student {
	
	int sid;
	String sname;
	String scourse;
	int sfee;
	
	public void methodname1()
	{
		System.out.println(sid);
		System.out.println(sname);
		System.out.println(scourse);
		System.out.println(sfee);
	}

	public static void main(String[] args) {
		
		Student s=new Student();
		s.sid=111;
		s.sname="rohit";
		s.scourse="testing";
		s.sfee=5000;
		s.methodname1();

	}
	

}
