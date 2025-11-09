package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;

public class DeletingCookies {

	public static void main(String[] args) throws IOException {
		
		WebDriverManager.chromedriver().setup();
		 WebDriver driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().deleteAllCookies();
		 //deleting one cookies
		// driver.manage().deleteCookieNamed("sessionkey");
		 //session cookies delete
		// driver.m
		 driver.get("https://www.google.com/");
		 //screenshot
		 TakesScreenshot sc= (TakesScreenshot)driver; //here we are typecasting our driver
		File src= sc.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\ABHAY KRISHNA\\Java2025\\Testing2025\\screenshots\\\\screenshot.png"));

	}

}
