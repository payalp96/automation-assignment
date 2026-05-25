package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
                     
                                                        //2. partialLinkText()    

                                                                        
public class selnmP {
	
	    public static void main(String[] args) {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://google.com");

	      
	      
	        WebElement partialLink = driver.findElement(By.partialLinkText("Search"));
	        partialLink.click();
	        
	        driver.quit();
	    }
	}

