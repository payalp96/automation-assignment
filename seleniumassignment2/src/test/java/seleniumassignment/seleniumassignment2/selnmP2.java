package seleniumassignment.seleniumassignment2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selnmP2 {
	 public static void main(String[] args) {
	    
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://example.com");
	        WebElement dropdown = driver.findElement(By.id("multi-select-menu"));
	        Select select = new Select(dropdown);
	        
	        if (select.isMultiple()) {                      
	        	
	        
	        	select.selectByVisibleText("Apple");   
	            select.selectByValue("orange_val");    
	            select.selectByIndex(3);
	            System.out.println("Multiple items selected successfully.");
	        }
	        driver.quit();
	 }
}
