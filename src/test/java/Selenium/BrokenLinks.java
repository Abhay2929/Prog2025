package Selenium;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URLConnection;
import java.util.List;
import java.net.URL;
import org.testng.asserts.SoftAssert;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException,  IOException{
		
		WebDriverManager.chromedriver().setup();
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 //broken URL
		 //java methodas will call the url and get the stats code
		
		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		List<WebElement>links= driver.findElements(By.cssSelector("li[class=\"gf-li\"] a"));
		SoftAssert a=new SoftAssert();
		
		for(WebElement link: links)
		{
			String url=link.getAttribute("href");
			HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
	         int responseCode = conn.getResponseCode();
	         System.out.println(responseCode);
	  //       Assert.assertTrue(responseCode<400, "This link with text"+link.getText()+"is broken code"+responseCode); This is hard assertion
	         a.assertTrue(responseCode<400, "This link with text"+link.getText()+"is broken code"+responseCode); //softassertion
	        
		}
		 
		 
		 a.assertAll();
		 
		 
		 
		 
		


	}

}
