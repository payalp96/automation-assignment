package program;
    import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
     
	
	                                                   //1. linkText()	             
	
	                                                                                  
public class selnmP1 {

	public static void main(String[] args) {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://google.com");

	        
	        WebElement exactLink = driver.findElement(By.linkText("About"));
	        exactLink.click();
	        
	        driver.quit();
	    }
	}






