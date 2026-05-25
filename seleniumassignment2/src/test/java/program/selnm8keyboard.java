package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;                       //keyboard event

public class selnm8keyboard {
	
	    public static void main(String[] args) {
	                                                       //2.keyboard event
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://google.com");
	        driver.manage().window().maximize();

	     
	        WebElement searchBox = driver.findElement(By.name("q"));

	    
	        Actions actions = new Actions(driver);

	       
	        actions.moveToElement(searchBox)
            .click()
            .keyDown(Keys.SHIFT)       
            .sendKeys("selenium")     
            .keyUp(Keys.SHIFT)         
            .sendKeys(" ")             
            .keyDown(Keys.CONTROL)     
            .sendKeys("a")          
            .sendKeys("c")             
            .keyUp(Keys.CONTROL)       
            .perform();                
	        
	        driver.quit();
	    }
}
