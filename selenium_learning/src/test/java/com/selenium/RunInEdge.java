package com.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

public class RunInEdge {

	public static void main(String[] args) throws InterruptedException {
		// 1.chrome driver
		 System.setProperty("webdriver.chrome.driver",
		 "C:\\Users\\payal\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
		 String url = "https://www.facebook.com/";
		 driver.manage().window().maximize();
		 driver.get(url);

		 //2.edge driver
		//System.setProperty("webdriver.edge.driver", "C:\\Users\\payal\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		//WebDriver driver = new EdgeDriver();
		//String url = "https://www.facebook.com/";
		//driver.manage().window().maximize();
		//driver.get(url);

		//3.firefox driver
		
				//System.setProperty("webdriver.firefox.driver", "C:\\Users\\payal\\Downloads\\geckodriver-v0.36.0-win64 (2)\\geckodriver.exe");
			    //WebDriver driver = new FirefoxDriver();
				//String url = "https://www.facebook.com/";
				//driver.manage().window().maximize();
				//driver.get(url);
				//Thread.sleep(3000);
				//driver.close();

	}
}
