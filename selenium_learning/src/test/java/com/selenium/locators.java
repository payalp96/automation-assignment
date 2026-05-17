package com.selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import driverconnection.driverconnection;

public class locators {
	public static void main(string[] Args)
	{
		String url="https://www.facebook.com/;"
		WebDriver driver=driverconnection.getdriver(url);
		
		WebElement emailele=driver.findElement(By.name("email"));
		emailele.sendKeys("selenium@gmail.com");
		
		webelemet passele=driver.findElement(By.name("pass"));
		passele.sendkeys("selenium@123");
		
	}
}
