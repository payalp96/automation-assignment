package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;


public class selnmP5 {                                                         
	 public static void main(String[] args) throws InterruptedException {
		 
		 WebDriver driver = new ChromeDriver();
		 
		 driver.get("https://demo.automationtesting.in/Register.html");
	        driver.manage().window().maximize();
	        
	        List<WebElement> radioButtons = driver.findElements(By.name("radiooptions"));
	        
	        System.out.println("Total radio buttons found: " + radioButtons.size());
	        
	        for (WebElement radio : radioButtons) {
	        	
	        	 String value = radio.getAttribute("value");
	        	 
	        	  if (!radio.isSelected()) {
	                  radio.click();
	                  System.out.println("Selected: " + value);
	                  
	                  
	                  Thread.sleep(1000); 
	              }
	          }
	        
	        driver.quit();
	    }
	
	        	 
	        	 
	        
	 }
	
	

	
	                    
	                   
