package com.TestNG;

//import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestSoftAssert {
	
	@Test
	public void SoftAssertion()
	{
		//System.out.println("Hard Assertion1 is successful");
		//Assert.assertEquals("A", "B"); // ("A", "A")
		//System.out.println("Hard Assertion2 is successful");
		
		SoftAssert soft=new SoftAssert();
		System.out.println("Soft Assertion1 is successful");
		soft.assertEquals("A", "A", "Soft Assertion1 is passed"); // ("A", "B", "Soft Assertion1 is failed")
		System.out.println("Soft Assertion2 is successful");
		soft.assertAll();
	}

}
