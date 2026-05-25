package program;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;


public class selnm13 {
	private WebDriver driver;

    @Before
    public void setUp() {
        
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }
    @Test
    public void testGmailLogin() {
        
        driver.get("https://google.com");

        
        WebElement emailInput = driver.findElement(By.id("identifierId"));
        emailInput.sendKeys("your_email@gmail.com");
        
        WebElement emailNext = driver.findElement(By.id("identifierNext"));
        emailNext.click();

        
        WebElement passwordInput = driver.findElement(By.name("password"));
        passwordInput.sendKeys("your_password");
        
        WebElement passwordNext = driver.findElement(By.id("passwordNext"));
        passwordNext.click();
    }
    @After
    public void tearDown() {
        
        if (driver != null) {
            driver.quit();
        }
    }
}

   

