package com.selenium;
import org.openqa.selenium.WebDriver;


public class driverconnection {
	public static webdriver getdriver(String url) {
		System.setproperty()
		WebDriver driver=new chromedriver();
		driver.manage().window().maximize();
		driver.get(url);
		return driver;
	}
}
