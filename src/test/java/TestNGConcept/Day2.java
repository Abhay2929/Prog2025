package TestNGConcept;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Day2 {
	
	@Test(groups= {"smoke"})
	public void loan()
	{
		System.out.println("Got Loan");
	}
	@BeforeTest
	public void prerequiste()
	{
		System.out.println("I will execute first");
	}
	//@AfterTest
	

}
