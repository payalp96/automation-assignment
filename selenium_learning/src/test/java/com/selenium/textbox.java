package com.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


import testconnection.driverconnection;

public class textbox {
	public static void main(String args) {
		String url="https://www.facebook.com/";
		WebDriver driver=driverconnection.getdriver(url);
		
		driver.findElement(By.linkText("create new account")).click();
		
		WebElement firstname= driver.findElement(By.id(""));
		firstname.sendKeys("payal");
		
		WebElement password= driver.findElement(By.id(" "));
		password.sendKeys("payal@123");
	
	}
}
