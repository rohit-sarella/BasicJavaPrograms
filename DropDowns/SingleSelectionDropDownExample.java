package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionDropDownExample {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
		driver.manage().window().maximize();
		
		WebElement course=driver.findElement(By.id("course"));
		Select courseName=new Select(course);
		List<WebElement>courseNameOptions=courseName.getOptions();
		int options=courseNameOptions.size();
		System.out.println(options);
		//System.out.println(courseNameOptions.size());
		
		for(int i=0;i<courseNameOptions.size();i++)
		{
			System.out.println(courseNameOptions.get(i).getText());
		}
		
		System.out.println("");
		
		for(WebElement options1:courseNameOptions)
		{
			System.out.println(options1.getText());
		}
		Thread.sleep(5000);
		
		courseName.selectByIndex(1);
		Thread.sleep(5000);
		courseName.selectByVisibleText("Python");
		Thread.sleep(5000);
		courseName.selectByValue("js");
		
		WebElement options2=courseName.getFirstSelectedOption();
		System.out.println("The first selected option is: "+options2.getText());
		
		List<WebElement> options3=courseName.getAllSelectedOptions();
		for(WebElement optionsInSingle:options3)
		{
			System.out.println("All selected options are: "+optionsInSingle.getText());
		}

	}

}
