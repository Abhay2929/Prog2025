package com.qa.Base;

import java.time.Duration;
import org.openqa.selenium.chrome.ChromeOptions;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingPlayStore {

	public static void main(String[] args) {
		
	/*	WebDriver driver=new ChromeDriver();
		driver.get("https://play.google.com/store/games?hl=en");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		*/
		System.setProperty("webdriver.chrome.driver", 
			    "C:\\Users\\ABHAY KRISHNA\\Downloads\\chrome-win64\\chromedriver.exe");

	        // ✅ Set up ChromeOptions to use your existing Google account
	        ChromeOptions options = new ChromeOptions();
	        
	        // Load your full Chrome profile path (from chrome://version)
	       options.addArguments("user-data-dir=C:\\Users\\ABHAY KRISHNA\\AppData\\Local\\Google\\Chrome\\User Data");
	        
	        // Use the correct profile directory (in your case: Default)
	       options.addArguments("profile-directory=Default");

	        // ✅ Start browser with existing profile session
	        WebDriver driver = new ChromeDriver(options);
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://play.google.com/store");



		

	}

}
