package program;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.time.Duration;

public class selnmp15 {
	WebDriver driver;

    @BeforeMethod
    public void setUp() {
        
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        
        
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        
        driver.get("https://facebook.com");
    }
    
    @Test
    public void verifyFacebookLogin() {
        
        driver.findElement(By.id("email")).sendKeys("your_email@example.com");
        
     
        driver.findElement(By.id("pass")).sendKeys("your_password123");
        
     
        driver.findElement(By.id("pass")).submit();
        
        try {
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.toLowerCase().contains("facebook"), 
                "Login page mismatch! Current title: " + pageTitle);
    }
    @AfterMethod
    public void tearDown() {
        
        if (driver != null) {
            driver.quit();
        }
    }
}
