package com.TestNG;

//import org.testng.Assert;
import org.testng.annotations.Test;

public class DependsOnMethodUsingTestNG {
	
	@Test
	public void Test1()
	{
		System.out.println("Test1 is successfull");
		//Assert.fail("login failed");
	}
	
	@Test //(dependsOnMethods="Test1")
	public void Test2()
	{
		System.out.println("Test2 is successfull");
	}
	
	@Test //(dependsOnMethods="Test2")
	public void Test3()
	{
		System.out.println("Test3 is successfull");
	}

}
