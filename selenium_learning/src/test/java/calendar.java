import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import brow_conn.BrowserConnection;

public class calendar {
	public static void main(String[] args) {
		String url="https://www.globalsqa.com/demo-site/datepicker/";
		WebDriver driver= BrowserConnection.getConnection(url);
		String myDate="25";
		String mymonth="March";
		String myyear="2023";
		
		WebElement iframe = driver.findElement(By.className("drmo-frame"));
		driver.switchTo().frame(iframe);
		System.out.println("switched");
		
		WebElement date= driver.findElement(By.id("datepicker"));
		date.click();
		
		WebElement currentyear=driver.findElement(By.className("ui-datepicker-year"));
		System.out.println(currentyear.getText());
		int y1=Integer.parseInt(myyear);
		int y2=Integer.parseInt(currentyear.getText());
		
		
		//for year
		while(!myyear.equals(driver.findElement(By.className("ui-datepicker-year")).getText())) {
			if(y1 > y2) {
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
				
			}else {
				driver.findElement(By.xpath("//*[@id= \"ui-datepicker-div\"]/div/a[2]/span")).click();
				
			}
				
		}
		//for month
		while(!mymonth.equals(driver.findElement(By.className("ui-datepicker-month")).getText())) {
			if(y1 > y2) {
				
				driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
				
			}else {
				 driver.findElement(By.xpath("//*[@id=\"ui-datepicker-div\"]/div/a[2]/span")).click();
			}
		}
		
		//for date
		List<WebElement> dates= driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
		for(WebElement d :dates) {
			if (d.getText().equals(myDate)) {
				d.click();
			}
		}
	
		
	}
	
	
}
