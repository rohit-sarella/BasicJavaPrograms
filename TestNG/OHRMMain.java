package com.TestNG;

//import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class OHRMMain extends OHRMBaseTest{
	
	@Test
	public void LoginTest()
	{
		//Implicit Wait
		//driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		//WebElement userName=driver.findElement(By.name("username"));
		//userName.sendKeys("UserName");
		
		//WebElement password=driver.findElement(By.name("password"));
		//password.sendKeys("Password@123");
		
		//WebElement login=driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button"));
		//login.click();
		
		//WebElement welcomeProperty=driver.findElement(By.id("welcome"));
		//welcomeProperty.click();
		
		//WebElement logout=driver.findElement(By.linkText("Logout"));
		//logout.click(); //(Cannot perform for that we use implicitlyWait method)
		
		WebElement userName=driver.findElement(By.id("username"));
		userName.sendKeys("Livetech");
		
		WebElement passWord=driver.findElement(By.id("password"));
		passWord.sendKeys("Tech@123");
		
		WebElement loginbutton=driver.findElement(By.id("Login"));
		loginbutton.click();
		
	}

}
