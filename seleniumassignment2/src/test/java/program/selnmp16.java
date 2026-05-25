package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class selnmp16 {
	  WebDriver driver;

	    @BeforeTest
	    public void setup() {
	  
	        driver = new ChromeDriver();
	        
	  
	        driver.manage().window().maximize();
	   
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	    
	        driver.get("https://gmail.com");
	    }
	    
	    @Test
	    public void testGmailLogin()  throws InterruptedException {
	    
	        WebElement emailField = driver.findElement(By.id("identifierId"));
	        
	   
	        emailField.sendKeys("your_email@gmail.com");
	        
	    
	        driver.findElement(By.id("identifierNext")).click();
	        
	        Thread.sleep(3000); 
	        
	     
	        String expectedTitle = "Gmail";
	        String actualTitle = driver.getTitle();
	        Assert.assertTrue(actualTitle.contains(expectedTitle), "Title match failed! Actual title was: " + actualTitle);
	    }

	    
	    @AfterTest
	    public void teardown() {
	     
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

