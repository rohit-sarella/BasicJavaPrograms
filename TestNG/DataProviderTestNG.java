package com.TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderTestNG {
	
	@DataProvider(name="logindata")
	public Object[][] getdata(){
		return new Object[][] {
			
			{"Livetech","Automation"},
			{"Live","Manual"},
			{"Tech","Testing"},
			{"LIVETECH","FULLSTACKTESTING"}
		};
	}
	
	@Test(dataProvider="logindata")
	public void LoginTest(String username,String password)
	{
		System.out.println("Username:"+username+" "+"Password:"+password);
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//Implicit Wait
		//driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		WebElement userName=driver.findElement(By.id("username"));
		userName.sendKeys("username");
		
		WebElement passWord=driver.findElement(By.id("password"));
		passWord.sendKeys("password");
		
		WebElement login=driver.findElement(By.id("Login"));
		login.click();
	}

}
