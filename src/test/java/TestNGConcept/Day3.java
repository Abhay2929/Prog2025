package TestNGConcept;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class Day3 {
	
	
	@BeforeMethod
	public void Bfmethod()
	{
		System.out.println("This is before method in day 3");
	}
	@BeforeClass
	public void beforeclass()
	{
		System.out.println("before executing any method in yhe class");
	}
	@Parameters({"URL","APIKey/username"})
	@Test
	public void WebloginCarLoan(String urlname, String key)
	{
		//Selenium code
		System.out.println("WebLoginCar");
		System.out.println(urlname);
		System.out.println(key);
	}
	
	@Test(groups= {"smoke"})
	public void MobileloginCarLoan()
	{
		//Appium
		System.out.println("MobileLogin");
	}
	@AfterClass
	public void afterclass()
	{
		System.out.println("After executing all the methods in the class");
	}
	
	@Test(enabled=false) //if we will weite this this mithod will not execute
	public void MobileloginCarLoan1()
	{
		//Appium
		System.out.println("MobileLogin1");
	}
	@BeforeSuite
	public void Bfsuite()
	{
		System.out.println("I am no 1");
	}
	
	@Test(dataProvider="getData")
	public void MobileloginCarLoan2(String username, String password)
	{
		//Appium
		System.out.println("MobileLogin2");
		System.out.println(username);
		System.out.println(password);
	}
	
	@Test(dependsOnMethods={"WebloginCarLoan"}) //we can give multiple depends on method by putting comma,"MobileloginCarLoan1"
	public void LoginAPICarLoan()
	{
		//Rest API Automation
		System.out.println("ApiLogin");
	}
	@DataProvider
	public Object[][] getData()
	{
		//1st combination username and password  - goog creadit history
		//2nd usernae password - no credit history
		//3rd fraudelent creadit history
		Object[][] data=new Object[3][2];  //three woes and two column
		//1st set data
		data[0][0]="FirstSetUsername";
		data[0][1]="Password";
		//column in the row are nothing but values for the particular combination (row)
		data[1][0]="SecondSetUserName";
		data[1][1]="SecondPassword";
		//3rd set
		data[2][0]="ThirdSetUserName";
		data[2][1]="ThirdPassword";
		
		//now we will trigger this all data with some test case
		return data;
		
	}

}
