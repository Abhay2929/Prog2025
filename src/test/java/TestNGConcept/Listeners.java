package TestNGConcept;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

//ITestListener interface which implements testng listeners
public class Listeners implements ITestListener //now we can use all the methods present in ItestListener
{

	@Override
	public void onTestStart(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("I successfully listeners pass code");
		}

	@Override
	public void onTestFailure(ITestResult result) {
		// screenshot code
		//response if api is failed
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
			}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
			}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
			}

	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		} 
	
	
	
	
	
	
	
	

}
