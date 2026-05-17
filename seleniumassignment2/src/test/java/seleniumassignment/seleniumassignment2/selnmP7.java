package seleniumassignment.seleniumassignment2;

import org.openqa.selenium.By;                                       
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class selnmP7 {
	public static void main(String[] args) {
       
        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
        WebDriver driver = new ChromeDriver();
        
        
        try {
            
            driver.get("https://demo.automationtesting.in/Register.html");
            driver.manage().window().maximize();

         
           
            WebElement skillsDropdown = driver.findElement(By.id("Skills"));
            
            Select selectSkill = new Select(skillsDropdown);
            
            selectSkill.selectByVisibleText("Adobe Photoshop");
            
            System.out.println("Skill successfully selected!");
            
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
           
          
        }
    }

}
