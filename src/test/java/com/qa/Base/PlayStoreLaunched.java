package com.qa.Base;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;

public class PlayStoreLaunched {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://play.google.com/store/games?hl=en");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		

	}

}
