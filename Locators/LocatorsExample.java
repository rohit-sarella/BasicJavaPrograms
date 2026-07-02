package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//id
		//Method 1
		//driver.findElement(By.id("username")).sendKeys("Livetech");
		
		//Method 2
		//WebElement usernameProperty=driver.findElement(By.id("username"));
		//usernameProperty.sendKeys("Testing Tools");
		
		//Method 3
		//String userName="Manual Testing";
		//By user=By.id("username");
		//WebElement user1=driver.findElement(user);
		//user1.sendKeys(userName);
		
		//name
		//WebElement username=driver.findElement(By.name("username"));
		//username.sendKeys("Testing");
		
		//classname
		//WebElement user=driver.findElement(By.className("input"));
		//user.sendKeys("Tech");
		
		//WebElement user1=driver.findElement(By.className("input"));
		//user1.sendKeys("Live");
		
		//link text()
		//WebElement forgot=driver.findElement(By.linkText("Forgot Your Password?"));
		//forgot.click();
		
		//partial linkText()
		//WebElement forgot=driver.findElement(By.partialLinkText("Forgot Your"));
		//forgot.click();
		
		//Example of linkText() and partial linkText()
		//WebElement custom=driver.findElement(By.linkText("Use Custom Domain"));
		//custom.click();
		
		//tagname
		//List<WebElement>links=driver.findElements(By.tagName("a"));
		//int link=links.size();
		//System.out.println(links.size());
		
		//Xpath (Absolute)
		//WebElement username=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/div[2]/div[3]/form/div[1]/div/input[1]"));
		//username.sendKeys("Testing");
		
		//Xpath (Relative)
		//WebElement user=driver.findElement(By.xpath("//*[@id=\"username\"]"));
		//user.sendKeys("Live");
		
		//WebElement user=driver.findElement(By.xpath("//input[@id='username']"));
		//user.sendKeys("testing tools");
		
		//cssSelector
		//WebElement user=driver.findElement(By.cssSelector("#username"));
		//user.sendKeys("tech");
		
		WebElement user=driver.findElement(By.cssSelector("input[id='username']"));
		user.sendKeys("fullstack testing tools");

	}

}
