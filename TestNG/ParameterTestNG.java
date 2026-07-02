package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterTestNG {
	
	@Test
	@Parameters({"username","password"})
	public void loginTest(String user,String pass)
	{
		System.out.println("username"+user);
		System.out.println("password"+pass);
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//Implicit Wait
		//driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		WebElement userName=driver.findElement(By.id("username"));
		userName.sendKeys("user");
		
		WebElement password=driver.findElement(By.id("password"));
		password.sendKeys("pass");
		
		WebElement login=driver.findElement(By.id("Login"));
		login.click();
	}

}
