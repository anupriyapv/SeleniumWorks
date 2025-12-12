package junitpkg;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPgm2 {
	
	ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver= new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
	}
	
	@Test
	public void alertmthd() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[contains(text(),'Alert with OK')]")).click();
		driver.findElement(By.xpath("//button[contains(@class, 'btn btn-danger')]")).click();
		
		Alert a=driver.switchTo().alert();
		String text=a.getText();
		System.out.println("Alert text = " + text);
		
		Thread.sleep(2000);
		a.accept();
		
		driver.findElement(By.xpath("//a[contains(text(),'Alert with OK & Cancel')]")).click();
		driver.findElement(By.xpath("//button[contains(@class, 'btn btn-primary')]")).click();
		
		Thread.sleep(2000);
		a.accept();
		
		driver.findElement(By.xpath("//a[contains(text(),'Alert with Textbox')]")).click();
		driver.findElement(By.xpath("//button[contains(@class, 'btn btn-info')]")).click();
		
		Thread.sleep(2000);
		a.accept();
		
	}

}
