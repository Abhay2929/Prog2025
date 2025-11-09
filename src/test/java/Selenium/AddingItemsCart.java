package Selenium;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddingItemsCart {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		int j = 0;

		// declare variable String="Cucumber"
		// for adding multiple product in cart first we need to store in a array
		String itemsNeeded[] = { "Cucumber", "Brocolli", "Beetroot" };

		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		Thread.sleep(3000);

		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

		for (int i = 0; i < products.size(); i++) {

			// Brocolli -1 kg

			String[] name = products.get(i).getText().split("-"); // this lopp will execute 30 times
			String formattedName = name[0].trim();

			// after getting product list we need to format it to get actual vegetable name

			// Check whether name you extracted is present or not
			// Convert array into arraylist for easy search
			// converting a array to array list because array will take less space and array
			// list is for complicated scenarios
			// how to convert array to array list

			List itemsNeededList = Arrays.asList(itemsNeeded);

			// now no need of this condition if (name.contains("Cucumber")) {
			// click on Add to cart
			if (itemsNeededList.contains(formattedName))
			{
				j++;
			driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
			if (j==itemsNeeded.length) {
				break; // using this we can break our loop
			}

			// when going through multiple items no need of break
			}
		}
	}

}
