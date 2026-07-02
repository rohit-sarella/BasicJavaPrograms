package com.TestNG;

import org.testng.annotations.Test;

public class TestNGGrouping {
	
	@Test(groups="sanity")
	public void test1()
	{
		System.out.println("Sanity test is successfull");
	}
	
	@Test(groups="regression")
	public void test2()
	{
		System.out.println("Regression test is successfull");
	}
	
	@Test(groups="sanity,regression")
	public void test3()
	{
		System.out.println("Both Sanity and Regression test is successfull");
	}

}
