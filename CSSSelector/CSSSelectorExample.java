package com.CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//1. Tagname#idvalue
		
		//WebElement userNameProperty=driver.findElement(By.cssSelector("input#username"));
		//userNameProperty.sendKeys("LiveTech");
		
		//2. Tagname.classname
		
		//WebElement username1=driver.findElement(By.cssSelector("input.input"));
		//username1.sendKeys("Live");
		
		//3. Tagname[attribute='value']
		
		//WebElement pass=driver.findElement(By.cssSelector("input[id='password']"));
		//pass.sendKeys("Tech");
		
		//4. Tagname.class[attribute='value']
		Thread.sleep(5000);
		WebElement login=driver.findElement(By.cssSelector("input.button[id='Login']"));
		login.click();

	}

}
