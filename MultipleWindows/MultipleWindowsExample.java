package com.MultipleWindows;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowsExample {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.gmail.com");
		driver.manage().window().maximize();
		String parentWindow=driver.getWindowHandle();
		System.out.println(parentWindow);
		
		WebElement help=driver.findElement(By.linkText("Help"));
		help.click();
		
		Set<String>childWindow=driver.getWindowHandles();
		System.out.println(childWindow);
		
		if(childWindow.contains(parentWindow))
		{
			System.out.println("pass");
		}
		else {
			System.out.println("fail");
		}

	}

}
