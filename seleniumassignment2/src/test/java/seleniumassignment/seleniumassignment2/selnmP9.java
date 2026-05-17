package seleniumassignment.seleniumassignment2;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class selnmP9 {
	
	 public static void main(String[] args) {
	        
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
	        
	        WebDriver driver = new ChromeDriver();
	        
	        try {
	            
	            driver.get("https://qavbox.github.io/demo/webtable/");
	            
	       
	            List<WebElement> allLinks = driver.findElements(By.tagName("a"));
	            
	            int totalLinks = allLinks.size();
	            System.out.println("Total number of hyperlinks on this page:" + totalLinks);
	            
	         
	            for (WebElement link : allLinks) {
	                String linkText = link.getText();
	                String url = link.getAttribute("href");
	                if (url != null && !url.isEmpty()) {
	                    System.out.println(linkText + " -> " + url);
	                }
	            }
	            
	        } finally {
	     
	            driver.quit();
	        }
	    }
	}


