package testconnection;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class driverconnection {

	public static WebDriver getdriver(String url) {
		// TODO Auto-generated method stub
		
		 System.setProperty("webdriver.chrome.driver",
				 "C:\\Users\\payal\\Downloads\\chromedriver-win64 (1)\\chromedriver-win64\\chromedriver.exe");
		 WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(url);
			return driver;
		 
		//return null;
	}

}
