package com.qa.Base;
import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;

public class ParaBankRegisterPage {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/register.htm");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//a[text()='Register']")).click();
		driver.findElement(By.xpath("//input[@id='customer.firstName']")).sendKeys("Abc");
		driver.findElement(By.xpath("//input[@id='customer.lastName']")).sendKeys("Singh");
		driver.findElement(By.xpath("//input[@id='customer.address.street']")).sendKeys("Hyderabad");
		driver.findElement(By.xpath("//input[@id='customer.address.city']")).sendKeys("Hybd");
		driver.findElement(By.xpath("//input[@id='customer.address.state']")).sendKeys("Telangana");
		driver.findElement(By.xpath("//input[@id='customer.address.zipCode']")).sendKeys("80002");
		driver.findElement(By.xpath("//input[@id='customer.phoneNumber']")).sendKeys("9800012343");
		driver.findElement(By.xpath("//input[@id='customer.ssn']")).sendKeys("200012");
		driver.findElement(By.xpath("//input[@id='customer.username']")).sendKeys("Abc123");
		driver.findElement(By.xpath("//input[@id='customer.password']")).sendKeys("@abc123@");
		driver.findElement(By.xpath("//input[@id='repeatedPassword']")).sendKeys("@abc123@");
		driver.findElement(By.xpath("//input[@value='Register']")).click();
		
		
		

	}

}
