package com.TestNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionTest {
	
	int Expected=5;
	int Actual=6;
	
	@Test
	public void assertionTest()
	{
		//Assert.assertEquals(Expected,Actual, "both are equal");
		//Assert.assertNotEquals(Expected,Actual, "both are not equal");
		//Assert.assertTrue(Actual>2, "true");
		//Assert.assertFalse(Actual<2, "true");
		//Assert.assertNull(Actual, "Object is null");
		Assert.assertNotNull(Actual, "Object is null");
	}

}
