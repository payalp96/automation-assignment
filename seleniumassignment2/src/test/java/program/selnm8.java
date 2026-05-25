package program;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;



public class selnm8 {                                          //1.mouse hover
	 
		 public static void main(String[] args) {
		        WebDriver driver = new ChromeDriver();
		        driver.get("https://chercher.tech");

		        
		        WebElement element = driver.findElement(By.id("sub-menu"));

		        
		        Actions actions = new Actions(driver);

		       
		        actions.moveToElement(element).perform();
		        driver.quit();
	    }
	}
	

        
	  