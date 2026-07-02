package com.KeyboardHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardHandlingExample {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		
		WebElement user=driver.findElement(By.id("userName"));
		user.sendKeys("LiveTech");
		
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("LiveTech123@gmail.com");
		
		WebElement current=driver.findElement(By.id("currentAddress"));
		current.sendKeys("Ameerpet,Hyderabad");
		
		Actions action=new Actions(driver);
		action.keyDown(Keys.CONTROL);
		action.sendKeys("a");
		action.keyUp(Keys.CONTROL);
		action.perform();
		
		action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();
		
		WebElement permanent=driver.findElement(By.id("permanentAddress"));
		action.sendKeys(Keys.TAB).perform();
		
		action.keyDown(Keys.CONTROL);
		action.sendKeys("v");
		action.keyUp(Keys.CONTROL);
		action.perform();

	}

}
