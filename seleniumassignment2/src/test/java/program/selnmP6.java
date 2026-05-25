package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

                                                
public class selnmP6 {

	
	    public static void main(String[] args) {
	        
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

	        WebDriver driver = new ChromeDriver();

	        try {
	            
	            driver.get("https://www.facebook.com");

	            
	           
	            WebElement fbLogo = driver.findElement(By.xpath("//img[@alt='Facebook']"));
	            
	            
	        
	            if (fbLogo.isDisplayed()) {
	                System.out.println("Facebook logo found successfully!");
	            } else {
	                System.out.println("Facebook logo is not visible.");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {
	            
	            driver.quit();
	        }
	    }
	}

               
