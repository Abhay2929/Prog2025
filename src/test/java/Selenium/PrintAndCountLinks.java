package Selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PrintAndCountLinks {

	public static void main(String[] args) throws InterruptedException {
		
		//1.Give me count of links on the page
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver=new ChromeDriver();
		 
		 driver.get("http://qaclickacademy.com/practice.php");
		 
		 System.out.println(driver.findElements(By.tagName("a")).size());
		 
		 //now we will find links  from footer section of the page
		 //for this we need to create sub set
		 
		 WebElement footerdriver=driver.findElement(By.id("gf-BIG"));
		 //instead of driver. we will use footerdriver.
		 System.out.println(footerdriver.findElements(By.tagName("a")).size());
		 
		 //in footer some particular row
		 
		 WebElement columndriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		 System.out.println(columndriver.findElements(By.tagName("a")).size());
		 
		 //click on each link in the column and check if the pages are opening
		 
		 for(int i=1;i<columndriver.findElements(By.tagName("a")).size();i++)
		 {
			 //for click on multiple link we can do
			String clickonlinkTab =Keys.chord(Keys.CONTROL,Keys.ENTER);
			 //columndriver.findElements(By.tagName("a")).get(i) .click();
			//if we write till here our script will fail because after click we aew nevagating to differet tab
			//instead of click we will pass the value in send keys.
			 columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
			 
			 //for getting all open windows title
			 Thread.sleep(5000);
		 }
			Set<String> abc= driver.getWindowHandles();
			Iterator<String> it=abc.iterator();
		 
			while(it.hasNext()) //if we put in while loop no need to write multiple time it.next
				//it.has next tell us whether next index is present or not
			{
				driver.switchTo().window(it.next()); //for switing window to next
				//it.next it actually moves to next index
				System.out.println(driver.getTitle());
			}
			 
		 }
		 
		 
		 
		 
		 
		 
	

	

}
