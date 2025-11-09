package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollingWithinTable {

	public static void main(String[] args) throws InterruptedException {

		 WebDriverManager.chromedriver().setup();
		 WebDriver driver=new ChromeDriver();
		 
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		 driver.manage().window().maximize();
		 //scrolling is not supported by selenium so, we will use java script
		 
		 JavascriptExecutor js=(JavascriptExecutor) driver;  //here we have done type casting
		 js.executeScript("window.scrollBy(0,500)"); //for scrolling window screen
		 Thread.sleep(8000);
		 js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		 //document is pointing dom structure and .querySelector is worked as java script locator
		 
		 //find all elements fro a row 
		List <WebElement> values =driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		
		int sum=0;
		for(int i=0;i<values.size();i++)
		{
			sum=sum+Integer.parseInt(values.get(i).getText());
			//get text will return the value in string formatte we need to convert in integer formate then we can calculate
		}
		System.out.println(sum);
		driver.findElement(By.cssSelector(".totalAmount")).getText();
		int total=Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
		
		Assert.assertEquals(sum, total);

	
		 
	}

}
