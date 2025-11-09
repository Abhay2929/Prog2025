package Selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowHandles {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		driver.findElement(By.cssSelector(".blinkingText")).click();
		//After switch different tab will open but focus will be on first tab
		//so changing focus to parent to child browser
		//by using driver.getwindowhandles we will get all the ids of open window
		
		Set<String> windows=driver.getWindowHandles(); //return type is Set<String> thats why given
		//switch to child window
		Iterator<String> it=windows.iterator(); //using iterator we will move from one windo to next window
		String parentId=it.next(); //we are storing in string, it will always store in string 
		//when we will give it.next control will go zero index
		
		String childId=it.next(); //for child window id
		driver.switchTo().window(childId); // here we need to pass the id's of which window we want to go
		
		//imp: if we are writing css for class we need to fill the space by using . ;
	  System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
		//for getting particular email id
		String emailId=driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		driver.switchTo().window(parentId);
		driver.findElement(By.id("username")).sendKeys(emailId);
	
	}

}
