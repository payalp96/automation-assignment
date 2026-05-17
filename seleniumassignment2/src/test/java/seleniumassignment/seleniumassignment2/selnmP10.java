package seleniumassignment.seleniumassignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class selnmP10 {
	 public static void main(String[] args) {
		 
	 
		 WebDriver driver = new ChromeDriver();
		 try {
	            
	            driver.get("https://qavbox.github.io/demo/webtable/");
	            
	            List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	            
	            int totalLinks = allLinks.size();
	            System.out.println("Total hyperlinks on the page: " + totalLinks);
	            
		  } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            
	            driver.quit();
	        }
	    }
	

	 }

