package com.Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FramesExample {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\SANJEEVA RAO\\OneDrive\\Desktop\\core java\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		driver.manage().window().maximize();
		
		WebElement frameProperty=driver.findElement(By.className("demo-frame"));
		driver.switchTo().frame(frameProperty);
		WebElement drag=driver.findElement(By.id("draggable"));
		String drag1=drag.getText();
		System.out.println(drag1);
		
		WebElement drop=driver.findElement(By.id("droppable"));
		String drop1=drop.getText();
		System.out.println(drop1);
		
		Actions action=new Actions(driver);
		action.dragAndDrop(drag, drop).build().perform();
		
		driver.switchTo().defaultContent();
		WebElement resizableProperty=driver.findElement(By.linkText("Resizable"));
		resizableProperty.click();

	}

}
