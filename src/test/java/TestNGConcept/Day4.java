package TestNGConcept;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day4 {
	
	@Parameters({"URL"})
	@Test
	public void WebloginHomeLoan(String uname)
	{
		//Selenium code
		System.out.println("WebLoginHome");
		System.out.println(uname);
	}
	
	@Test(groups= {"smoke"})
	public void MobileloginHomeLoan()
	{
		//Appium
		System.out.println("MobileLogin");
	}
	
	@Test
	public void LoginAPIHomeLoan()
	{
		//Rest API Automation
		System.out.println("ApiLogin");
	}

}
