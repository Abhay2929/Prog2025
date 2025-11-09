package Selenium;

import java.time.Duration;
import java.util.NoSuchElementException;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.FluentWait;

public class FluentWaitTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
		driver.findElement(By.cssSelector("[id='start'] button")).click(); // in css only need space for moving to child
		// in xpath we need / for moving parent to child

		// FluentWait is also one of the class which is implementing Wait interface
		// just like chrome driver implementing WebDriver Interface

		Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30))
				.pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
		/*
		 * Wait<WebDriver> wait: You're creating a Wait object for a WebDriver instance.
		 * 
		 * new FluentWait<>(driver): You're creating a FluentWait on the driver.
		 * 
		 * .withTimeout(Duration.ofSeconds(30)): Max total wait time = 30 seconds.
		 * 
		 * .pollingEvery(Duration.ofSeconds(3)): Selenium checks the condition every 3
		 * seconds.
		 * 
		 * .ignoring(NoSuchElementException.class): If the element isn’t found, Selenium
		 * ignores the exception and keeps trying until timeout.
		 */

		WebElement foo = wait.until(new Function<WebDriver, WebElement>() {
			public WebElement apply(WebDriver driver) {
				if(driver.findElement(By.cssSelector("[id='finish'] h4")).isDisplayed())
				{
					return driver.findElement(By.cssSelector("[id='finish'] h4"));
				} else {
					return null;
				}
				
				
				//WebElement foo = wait.until(driver -> driver.findElement(By.cssSelector("#finish h4")));
				
				/*
				 * If you're using Java 8+, the same can be written more cleanly:
				 * 
				 * WebElement foo = wait.until(driver ->
				 * driver.findElement(By.cssSelector("#finish h4"))); driver ->
				 * driver.findElement(By.cssSelector("#finish h4")) This is a lambda expression,
				 * a concise way of writing a function in Java.
				 * 
				 * It means:
				 * 
				 * For each attempt, take the driver object and try to find an element with the
				 * CSS selector #finish h4.
				 * 
				 * If the element is found, it is returned, and waiting stops.
				 * 
				 * If it throws a NoSuchElementException, FluentWait catches it and tries again
				 * until timeout.
				 * 
				 * 
				 */
			}
		});
		System.out.println(driver.findElement(By.cssSelector("[id='finish'] h4")).getText());
		/*Fluent wait finds the web Element repeatedly at regular intervals of time untilthe timeouts till the object gets found
		 * Unlike WebDriver wait, we need to build customized wait methods based on condition.
		 * Both WebDriverWait and FluentWait classes implements wait interface.
		 */

	}

}
