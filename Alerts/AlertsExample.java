package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement alert=driver.findElement(By.id("alert1"));
		alert.click();
		Thread.sleep(5000);
		
		Alert alertMessage=driver.switchTo().alert();
		//alertMessage.accept();
		
		//driver.switchTo().alert().accept();
		
		//driver.switchTo().alert().dismiss();
		
		String text=alertMessage.getText();
		System.out.println(text);
		//System.out.println(alertMessage.getText());
		
		//alertMessage.sendKeys("LiveTech"); (if it is editable we can edit but here it is not editable)

	}

}
