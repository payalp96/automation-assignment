

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import testconnection.driverconnection;

public class windowswitch {
	public static void main(String[] args) {
		String url="https://demo.guru99.com/popup.php";
		WebDriver driver=driverconnection.getdriver(url);
		
		WebElement link=driver.findElement(By.linkText("click here"));
		link.click();
		
		String mainwin=driver.getWindowHandle();
		
		Set<String> allwin=driver.getWindowHandles();
		
		for(String s:allwin) {
			System.out.println(s);
			if(!s.equals(mainwin)) {
				driver.switchTo().window(s);
				WebElement email =driver.findElement(By.name("emailid"));
				email.sendKeys("selenium@gamil.com");
				
				WebElement btn =driver.findElement(By.name("btnlogin"));
				btn.click();
			}
		}
	}
	
}
