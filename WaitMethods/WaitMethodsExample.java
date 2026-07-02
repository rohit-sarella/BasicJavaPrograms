package com.WaitMethods;

//import java.time.Duration;
//import java.util.NoSuchElementException;
//import java.util.concurrent.TimeUnit;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.FluentWait;
//import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitMethodsExample {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		//Implicit Wait
		//driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		
		//WebElement userName=driver.findElement(By.name("username"));
		//userName.sendKeys("UserName");
		
		//WebElement password=driver.findElement(By.name("password"));
		//password.sendKeys("Password@123");
		
		//WebElement login=driver.findElement(By.className("oxd-button oxd-button--medium oxd-button--main orangehrm-login-button"));
		//login.click();
		
		//WebElement welcomeProperty=driver.findElement(By.id("welcome"));
		//welcomeProperty.click();
		
		//WebElement logout=driver.findElement(By.linkText("Logout"));
		//logout.click(); (Cannot perform for that we use implicitlyWait method)
		
		//Explicit Wait (Another way to perform logout method)
		//By logoutProperty=By.linkText("Logout");
		//WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		
		//WebElement logOut=wait.until(ExpectedConditions.visibilityOfElementLocated(logoutProperty));
		//logOut.click();
		
		//Fluent Wait
		//FluentWait<WebDriver>wait=new FluentWait<WebDriver>(driver);
		//wait.withTimeout(Duration.ofSeconds(30));
		//wait.pollingEvery(Duration.ofSeconds(5));
		//wait.ignoring(NoSuchElementException.class);
		//WebElement logouT=wait.until(ExpectedConditions.visibilityOfElementLocated(logoutProperty));
		//logouT.click();

	}

}
