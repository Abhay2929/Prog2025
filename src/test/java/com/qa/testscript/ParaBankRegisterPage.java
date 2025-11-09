package com.qa.testscript;


import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import java.time.Duration;

public class ParaBankRegisterPage {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://parabank.parasoft.com/parabank/register.htm");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void registerUserTest() {
        driver.findElement(By.xpath("//a[text()='Register']")).click();
        driver.findElement(By.id("customer.firstName")).sendKeys("Abc");
        driver.findElement(By.id("customer.lastName")).sendKeys("Singh");
        driver.findElement(By.id("customer.address.street")).sendKeys("Hyderabad");
        driver.findElement(By.id("customer.address.city")).sendKeys("Hybd");
        driver.findElement(By.id("customer.address.state")).sendKeys("Telangana");
        driver.findElement(By.id("customer.address.zipCode")).sendKeys("80002");
        driver.findElement(By.id("customer.phoneNumber")).sendKeys("9800012343");
        driver.findElement(By.id("customer.ssn")).sendKeys("200012");
        driver.findElement(By.id("customer.username")).sendKeys("Abc123");
        driver.findElement(By.id("customer.password")).sendKeys("@abc123@");
        driver.findElement(By.id("repeatedPassword")).sendKeys("@abc123@");
        driver.findElement(By.xpath("//input[@value='Register']")).click();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

