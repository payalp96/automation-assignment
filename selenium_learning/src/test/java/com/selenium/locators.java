package com.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import testconnection.driverconnection;

public class locators {
	public static void main(String[] Args)
	{
		String url="http://www.facebook.com";
		WebDriver driver= driverconnection.getdriver(url);
		
		WebElement emailEle=driver.findElement(By.name("email"));
		emailEle.sendKeys("selenium@gmail.com");
		
		WebElement passEle=driver.findElement(By.name("pass"));
		passEle.sendKeys("selenium@123");
		
	}
}
