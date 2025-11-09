package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class IncreaseCountDropdown {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(3000);
		
		//for stopping while loop we will create one variable first
		/*int i=1; //first we need to insilize
		//while(true) //when we give while is true it will execute continuously
		while(i<5)  //4 times this loop will execute  //condition
		{
			driver.findElement(By.id("hrefIncAdt")).click(); //if we want to increase count we will take the help of while loop
			i++; //increment
		}*/
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		
		for(int i=1;i<5;i++)
		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());

	}

}
