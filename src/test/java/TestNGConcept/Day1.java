package TestNGConcept;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Day1 {
	
	
	@AfterTest
	public void lastExecution()
	{
		System.out.println("I will execute last"); //it will execute at the end of the oersonal loan test cases
		//After test scope is under the folder only
		//suite is parent of all the test folder, no matter how many test folder we have or class file we have
		//
	}
	@Test
	public void Demo()
	{
	System.out.println("Hello");
	}
	
	@Test
	public void SecondTest()
	{
		System.out.println("Bye");
	}
	@AfterSuite
	public void Afsuite()
	{
		System.out.println("Completed Suite");
	}
	@AfterMethod
	public void Afmethod()
	{
		System.out.println("This is after method in day 1");
	}

}
