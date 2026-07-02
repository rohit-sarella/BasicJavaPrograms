package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
		String Expected_title="Login";
		System.out.println(Expected_title);
		
		String ActualTitle=driver.getTitle();
		System.out.println(ActualTitle);
		
		//if(Expected_title.equals(ActualTitle))
		//{
			//System.out.println("pass");
		//}
		//else
		//{
			//System.out.println("fail");
		//}
		
		//if(Expected_title.equalsIgnoreCase(ActualTitle))
		//{
			//System.out.println("pass");
		//}
		//else
		//{
			//System.out.println("fail");
		//}
		
		if(Expected_title.equals(ActualTitle))
		{
			System.out.println("pass");
		}
			else
		{
			System.out.println("fail");
		}


	}

}
