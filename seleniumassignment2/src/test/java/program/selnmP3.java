package program;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.Set;
import dataconnection.autoconnection;

                                                          
public class selnmP3 {
   
	public static void main(String[] args) {
       
		
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications"); 
        WebDriver driver = new ChromeDriver(options);   
        driver.manage().window().maximize();
        
        
        try {
            
            driver.get("https://herokuapp.com");
            
            driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
            Alert simpleAlert = driver.switchTo().alert();
            System.out.println("Alert Text: " + simpleAlert.getText()); 
            simpleAlert.accept(); 
            
            driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
            driver.switchTo().alert().dismiss();
            
            driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
            Alert promptAlert = driver.switchTo().alert();
            promptAlert.sendKeys("Hello Java!"); 
            promptAlert.accept();
            
            driver.get("https://herokuapp.com");
            String mainWindow = driver.getWindowHandle(); 
            driver.findElement(By.linkText("Click Here")).click();
            
            
            Set<String> allWindows = driver.getWindowHandles(); 
            for (String handle : allWindows) {
                if (!handle.equals(mainWindow)) {
                    driver.switchTo().window(handle); 
                    System.out.println("New Window Title: " + driver.getTitle());
                    driver.close(); 
                }
            }
            
            
            driver.switchTo().window(mainWindow);

            
            
            driver.get("https://herokuapp.com");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }
}

	


