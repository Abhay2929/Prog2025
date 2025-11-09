package Selenium;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ExplicitWait {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
	
		WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(5));

		String itemsNeeded[] = { "Cucumber", "Brocolli", "Beetroot" };

		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);
		addItems(driver,itemsNeeded);
		/*ImplicitWait iw=new ImplicitWait();
		iw.addItems(driver, itemsNeeded);
         */ //without creating object inside the main we well access throgh static method
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoCode")));
		driver.findElement(By.cssSelector(".promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector(".promoBtn")).click();
		
		//ExplicitWait
		
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
		
	}
	public static void addItems(WebDriver driver,String itemsNeeded[])
	{
		int j = 0;	
	
	List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

	for (int i = 0; i < products.size(); i++) {

		// Brocolli -1 kg

		String[] name = products.get(i).getText().split("-"); // this lopp will execute 30 times
		String formattedName = name[0].trim();
		List itemsNeededList = Arrays.asList(itemsNeeded);
		if (itemsNeededList.contains(formattedName))
		{
			j++;
		driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
		if (j==itemsNeeded.length) {
			break; 
		}

	
		}
	}
	}

}
