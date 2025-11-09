package Selenium;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.*;

public class SSLCheck {
	/*
	 * SSL (Secure Sockets Layer) Certification is a digital certificate
	 *  that authenticates a website’s identity and enables an encrypted connection between a web server and a browser.
	 */

	public static void main(String[] args) {
		
		ChromeOptions options=new ChromeOptions(); //by using chromeoptions we are accepting these type of certifications
		options.setAcceptInsecureCerts(true);
		//if we want to open any pluging like any thing which are on google home page then for this we can do
		//options.addExtensions("")//provide the extension path in this method
		
		//Set proxy  at run time
		// for proxy we have a another class 
		Proxy proxy= new Proxy();
		proxy.setHttpProxy("ipaddress:4444"); //provide the proxy string value we need to provide
		options.setCapability("proxy", proxy); // here pass the proxy as a second argument
		 WebDriverManager.chromedriver().setup();
		 WebDriver driver=new ChromeDriver(options);  //here we are passing the behaviour of chromeoptions
		 
		 driver.get("https://expired.badssl.com/");
		 System.out.println(driver.getTitle());
		 
		 
		 

	}

}
