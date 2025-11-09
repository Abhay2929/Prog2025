package com.qa.pages;

import org.openqa.selenium.WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.github.dockerjava.api.model.Driver;
import com.qa.Base.ParaBankLoginPage;

public class RequestLonParabank extends ParaBankLoginPage {
	
	public void applyForLoan() {
	WebElement wb=driver.findElement(By.xpath("//a[text()='Request Loan']"));
	String linktext=wb.getText();
	System.out.println(linktext);
	wb.click();
	}

	public static void main(String[] args) {
		RequestLonParabank rk=new RequestLonParabank();
		rk.loginToParaBank();
		rk.applyForLoan();
		

	}

}
