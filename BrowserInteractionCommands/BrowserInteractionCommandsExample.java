package com.BrowserInteractionCommands;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserInteractionCommandsExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		
		//get()
		driver.get("https://www.ajio.com/");
		
		//maximize()
		driver.manage().window().maximize();
		
		//getPageSource()
		String code=driver.getPageSource();
		System.out.println(code);
		
		//getTitle()
		String title=driver.getTitle();
		System.out.println(title);
		
		//getCurrentUrl()
		String url=driver.getCurrentUrl();
		System.out.println(url);
		
		//navigate().to()
		driver.navigate().to("https://www.flipkart.com/");
		Thread.sleep(5000);
		//navigate().back()
		driver.navigate().back();
		Thread.sleep(5000);
		//navigate().forward()
		driver.navigate().forward();
		Thread.sleep(5000);
		//navigate().refresh()
		driver.navigate().refresh();
		
		//close()
		driver.close();
		
		//quit()
		//driver.quit();

	}

}
