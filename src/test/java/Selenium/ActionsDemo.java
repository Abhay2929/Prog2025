package Selenium;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.interactions.*;

public class ActionsDemo {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Actions act=new Actions(driver);
		WebElement move=(driver.findElement(By.id("nav-link-accountList-nav-line-1")));
		act.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello");
		act.moveToElement(move).contextClick().build().perform();
		//act.moveToElement(move).build().perform();

	}

}
