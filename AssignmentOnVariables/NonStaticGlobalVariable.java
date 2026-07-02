package com.AssignmentOnVariables;

public class NonStaticGlobalVariable {
	
	int engineering=40;

	public static void main(String[] args) {
		
		NonStaticGlobalVariable obj=new NonStaticGlobalVariable();
		
		System.out.println("The value of engineering is: "+obj.engineering);

	}

}
