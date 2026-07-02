package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectionDropDownExample2 {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		WebElement ide=driver.findElement(By.id("ide"));
		Select ideName=new Select(ide);
		List<WebElement>ideNameOptions=ideName.getOptions();
		int options=ideNameOptions.size();
		System.out.println(options);
		//System.out.println(ideNameOptions.size());
		
		for(int i=0;i<ideNameOptions.size();i++)
		{
			System.out.println(ideNameOptions.get(i).getText());
		}
		
		System.out.println("");
		
		for(WebElement options1:ideNameOptions)
		{
			System.out.println(options1.getText());
		}
		Thread.sleep(5000);
		
		ideName.selectByIndex(0);
		Thread.sleep(5000);
		ideName.selectByVisibleText("NetBeans");
		Thread.sleep(5000);
		ideName.selectByValue("ij");
		
		WebElement options2=ideName.getFirstSelectedOption();
		System.out.println("The first selected option is: "+options2.getText());
		
		List<WebElement> options3=ideName.getAllSelectedOptions();
		for(WebElement optionsInSingle:options3)
		{
			System.out.println("All selected options are: "+optionsInSingle.getText());
		}
		Thread.sleep(5000);
		// ideName.deselectByValue("ij");
		
		ideName.deselectAll();

	}

}
