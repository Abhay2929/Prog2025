package Selenium;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.testng.Assert;

public class WebTableSorting {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		//Click on column
		driver.findElement(By.xpath("//tr/th[1]")).click();
		
		
		//capture all the web Element into list
		List<WebElement> elementsList=driver.findElements(By.xpath("//tr/td[1]"));
		//capture text of all webEleent into new list
		List<String> originalList=elementsList.stream().map(s->s.getText()).collect(Collectors.toList());
		//we will apply sort in the list 
		List<String> sortedlist=originalList.stream().sorted().collect(Collectors.toList());
	
		
		//compare original list vs sorted list
		Assert.assertTrue(originalList.equals(sortedlist));
		
		//get the price of Beans 
		//scan the name columan with the get text->Bens->print the price of rice
		
		List<String> price=elementsList.stream().filter(s->s.getText().contains("Beans")).
				map(s->getPriceVeggie(s)).collect(Collectors.toList()); //here we used custom method getPrice
		price.forEach(a->System.out.println(a));
		
		
		
		
		private static String getPriceVeggie(WebElement s)
		{
			String pricevalue=s.findElement(By.xpath("following-sibling::td[1]")).getText();
			
			
			return null;
		}
		
		
		
		
		

	}

}
