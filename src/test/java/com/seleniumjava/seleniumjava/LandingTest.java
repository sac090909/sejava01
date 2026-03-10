package com.seleniumjava.seleniumjava;

import java.time.Duration;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LandingTest {
	

	   @Test
	   public void loginTest() {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
		
		LandingPage landingPage = new LandingPage(driver);
		landingPage.goToUrl();
		landingPage.submitLogin("bofa@test.com", "Test@123");
        
        System.out.println("Login successful");
		driver.quit();
	}
	
	
}
