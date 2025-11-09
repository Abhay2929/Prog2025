package com.qa.Base;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ParaBankLoginPage {
	protected WebDriver driver;


	//public static void main(String[] args)
	public void loginToParaBank() {
		
		  ChromeOptions options = new ChromeOptions();
		    options.addArguments("--remote-allow-origins=*");  // Fix for Chrome 138+

		    driver = new ChromeDriver(options);  // ✅ Must succeed
		    System.out.println("Driver initialized: " + driver);  
		//WebDriver driver=new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Abc123");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("@abc123@");
		driver.findElement(By.xpath("//input[@value='Log In']")).click();

	
	}

}
