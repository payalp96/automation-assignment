package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.testng.annotations.AfterMethod;





public class selnmp17 {
	 WebDriver driver;

	    @BeforeMethod
	    public void setUp() {
	       
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://facebook.com");
	    }
	    
	    @Test(dataProvider = "loginData")
	    public void testFacebookLogin(String email, String password) {
	     
	    	 driver.findElement(By.id("email")).clear();
	         driver.findElement(By.id("email")).sendKeys(email);
	         
	         driver.findElement(By.id("pass")).clear();
	         driver.findElement(By.id("pass")).sendKeys(password);
	         
	       
	         driver.findElement(By.name("login")).click();
	    }
	    @DataProvider(name = "loginData")
	    public Object[][] getData() {
	        return new Object[][] {
	            { "user1@example.com", "Password123" },
	            { "user2@example.com", "SecurePass456" },
	            { "user3@example.com", "LetMeIn789" }
	        };
	    }
	    @AfterMethod
	    public void tearDown() {
	        
	        if (driver != null) {
	            driver.quit();
	        }
	    }
}
