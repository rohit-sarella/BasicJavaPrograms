package com.MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverActionsExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//Just Example to perform you should have an account in the website
		//WebElement username=driver.findElement(By.id("username"));
		//username.sendKeys("SARELLA");
		
		//WebElement password=driver.findElement(By.id("password"));
		//password.sendKeys("Rohit@123");
		
		//WebElement login=driver.findElement(By.id("Login"));
		//login.click();
		
		//orange hrm website(different)
		//WebElement pim=driver.findElement(By.id("menu_pim_viewPimModule"));
		//Actions action=new Actions(driver);
		//action.moveToElement(pim).build().perform();
		
		//WebElement pimConfigure=driver.findElement(By.id("menu_pim_Configuration"));
		//Actions action1=new Actions(driver);
		//action1.moveToElement(pimConfigure).build().perform();
		//Thread.sleep(5000);
		//WebElement dataImport=driver.findElement(By.id("menu_admin_pimCsvImport"));
		//dataImport.click();
		
	}

}
