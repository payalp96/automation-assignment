import testconnection.driverconnection;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;



public class scroll {
	public static void main(String[] args) {
		String url="https://demoqa.com/";
		WebDriver driver=driverconnection.getdriver(url);
		
		JavascriptExecutor js=(JavascriptExecutor) driver;
		 
		//scroll by pixels
		//js.executeScript("window.scrollBy(0,350)","");
		
		//2.scroll by element
		WebElement intersection=driver.findElement(By.xpath("//*[@id=\"root\"]/div/div/div[2]/div/a[5]/div/div/div/[3]/h5"));
		js.executeScript("arguments[0].scrollIntoview();",intersection);
		
		//3.scroll by bottom/height
		//js.executeScript("window.scrollby(0,document.body.scrollheight)");
	}
}
