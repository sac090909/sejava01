package com.seleniumjava.seleniumjava;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {

	WebDriver driver;
	public LandingPage(WebDriver driver) {

		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy (id="userEmail") WebElement userEmail;
	@FindBy (id="userPassword") WebElement userPassword;
	@FindBy (xpath="//input[@name='login']") WebElement submitBtn;
	
	public void goToUrl () {
		
	driver.get("https://rahulshettyacademy.com/client");	
		
	}
	
	public void submitLogin(String email, String password ) {
		
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		submitBtn.click();
		
	}
	
	
}
