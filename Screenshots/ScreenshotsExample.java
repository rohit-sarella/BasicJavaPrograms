package com.Screenshots;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;

//import java.io.File;
//import java.io.IOException;

//import org.apache.commons.io.FileUtils;
//import org.openqa.selenium.OutputType;
//import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenshotsExample {

	public static void main(String[] args) {  //throws IOException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		//File screenshot=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(screenshot, new File(".\\Screenshot\\SalesforceHomePage.png"));
		
		//WebElement salesforceLogin=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div/div/div[2]"));
		//File screenshot=salesforceLogin.getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(screenshot, new File(".\\Screenshot\\SalesforceLoginTable.png"));
		
		//WebElement salesforceLogo=driver.findElement(By.id("logo"));
		//File screenshot=salesforceLogo.getScreenshotAs(OutputType.FILE);
		//FileUtils.copyFile(screenshot, new File(".\\Screenshot\\SalesforceLogo.png"));


	}

}
