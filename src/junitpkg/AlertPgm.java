package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPgm {
	
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("file:///C:/Users/anupr/Desktop/Selenium%20Works/Alert.html");
	}
	
	@Test
	public void alertmthd() throws InterruptedException
	{
		driver.findElement(By.xpath("/html/body/input[1]")).click();
		
		Alert a=driver.switchTo().alert();
		String text=a.getText();
		System.out.println("Alert text = " + text);
		
		Thread.sleep(2000);
		a.accept();
		
		driver.findElement(By.xpath("/html/body/input[2]")).sendKeys("abc");
		driver.findElement(By.xpath("/html/body/input[3]")).sendKeys("abc");
		driver.findElement(By.xpath("/html/body/input[4]")).click();
	}

}
