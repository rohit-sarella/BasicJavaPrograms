package com.OOPS;

public class E extends D{
	
	public void selGrid()
	{
		System.out.println("Selenium GRID");
		System.out.println(x+y);
	}

	public static void main(String[] args) {
		E obj=new E();
		obj.selRC();
		obj.selWebDriver();
		obj.selGrid();

	}

}
