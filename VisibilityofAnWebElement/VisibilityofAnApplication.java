package com.VisibilityofAnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityofAnApplication {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		WebElement logoProperty=driver.findElement(By.id("logo"));
		boolean displayed=logoProperty.isDisplayed();
		System.out.println(displayed);
		
		WebElement user=driver.findElement(By.id("username"));
		boolean enabled=user.isEnabled();
		System.out.println(enabled);
		
		WebElement remember=driver.findElement(By.id("rememberUn"));
		boolean selected=remember.isSelected();
		System.out.println(selected);
		remember.click();
		boolean selected1=remember.isSelected();
		System.out.println(selected1);
	}

}
