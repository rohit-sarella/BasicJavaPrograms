package com.ScrollDowns;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollDownsExample {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		
		Thread.sleep(5000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		
		//Scenario 1
		//js.executeScript("window.scrollBy(0,1000)", "");
		
		Thread.sleep(5000);
		//js.executeScript("window.scrollBy(0,-1000)", "");
		
		//Scenario 2
		//WebElement forgotProperty=driver.findElement(By.linkText("Forgot Password"));
		//js.executeScript("arguments[0].scrollIntoView();", forgotProperty);
		
		//Scenario 3
		js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

	}

}
