package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
public class selnmP4 {
	                                                        
	 public static void main(String[] args) {
	        
	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	        try {
	           
	            driver.get("https://accounts.google.com/signup");

	          
	            
	            driver.findElement(By.id("firstName")).sendKeys("TestUser");
	        
	            driver.findElement(By.xpath("//span[contains(text(),'Next')]")).click();

	            System.out.println("Form filled. Phone verification might be required.");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
	    

