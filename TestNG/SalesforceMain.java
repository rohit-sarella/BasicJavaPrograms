package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class SalesforceMain extends SalesforceBaseTest {
	
	@Test
	public void testing()
	{
		WebElement userName=driver.findElement(By.id("username"));
		userName.sendKeys("Livetech");
		
		WebElement passWord=driver.findElement(By.id("password"));
		passWord.sendKeys("Tech@123");
		
		WebElement loginbutton=driver.findElement(By.id("Login"));
		loginbutton.click();
		
	}

}
