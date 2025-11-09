package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class FrameTest {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://jqueryui.com/droppable/");
		//driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame"))); //tagname.classname //by string value
		//foe knowing how many frames are available on the web page
		System.out.println(driver.findElement(By.tagName("iframe")).getSize());
		driver.switchTo().frame(0); //by index
		//driver.findElement(By.id("draggable")).isDisplayed();
		
		Actions a=new Actions(driver);
		WebElement source=driver.findElement(By.id("draggable"));
		WebElement target=driver.findElement(By.id("droppable"));

		a.dragAndDrop(source, target).build().perform();
		//comming out side to the frame
		driver.switchTo().defaultContent();
		

	}

}
