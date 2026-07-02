package com.EditBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class EditBoxExample {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		WebElement user=driver.findElement(By.id("username"));
		user.sendKeys("Livetech");
		
		String username=user.getAttribute("value");
		System.out.println(username);
		
		WebElement forgot=driver.findElement(By.linkText("Forgot Your Password?")); //Use Custom Domain
		String obj=forgot.getAttribute("id");
		System.out.println(obj);
		
		String obj1=forgot.getText();
		System.out.println(obj1);
	}

}
