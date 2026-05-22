import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import testconnection.driverconnection;

public class iframe {
	public static void main (String args[]) {
		String url ="https://demoqa.com/frames";
		WebDriver driver =driverconnection.getdriver(url);
		
		WebElement iframe1 =driver.findElement(By.id("frame1"));
		driver.switchTo().frame(iframe1);
		
		WebElement text1=driver.findElement(By.id("sampleHeading"));
		System.out.println(text1.getText());
		
		driver.switchTo().window(driver.getWindowHandle());
		
		WebElement iframe2 = driver.findElement(By.id("frame2"));
		driver.switchTo().frame(iframe2);
		
		WebElement text2 = driver.findElement(By.id("sampleHeading"));
		System.out.println(text2.getText());
		
	}

}
