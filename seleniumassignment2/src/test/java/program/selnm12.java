package program;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class selnm12 {
	 private WebDriver driver;

	    @BeforeEach
	    public void setUp() {
	       
	        driver = new ChromeDriver();
	        
	     
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	   
	        driver.manage().window().maximize();
	    }
	    
	    @Test
	    public void testFacebookLogin() {
	   
	        driver.get("https://facebook.com");

	    
	        WebElement emailField = driver.findElement(By.id("email"));
	        emailField.sendKeys("your_email@example.com");

	      
	        WebElement passwordField = driver.findElement(By.id("pass"));
	        passwordField.sendKeys("your_password_123");

	    
	        WebElement loginButton = driver.findElement(By.name("login"));
	        loginButton.click();
	        
	   
	        String currentUrl = driver.getCurrentUrl();
	        assertTrue(currentUrl.contains("facebook.com"));
	    }

	    @AfterEach
	    public void tearDown() {
	    
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}

