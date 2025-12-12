package junitpkg;

import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkCount {
	
ChromeDriver driver;
	
	@Before
	public void setup()
	{
		driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();	
	}
	
	@Test
	public void login()
	{
		List<WebElement> li=driver.findElements(By.tagName("a"));
		int linkcount=li.size();
		
		if(linkcount==30)
		{
			System.out.println("True");
		}
		else
		{
			System.out.println("False");
		}
		
		
		for(WebElement e:li)
		{
			String lin=e.getDomAttribute("href");
			String linktext=e.getText();
			System.out.println(lin + "---" + linktext);
		}
		
		
		System.out.println("No of Links : " + linkcount);
		
//		WebElement forget=driver.findElement(By.xpath("//a[contains(text(),'Forgotten password?')]"));
//		System.out.println(forget.getText());
//		
//		String link=forget.getDomAttribute("href");
//		System.out.println(link);
	}
	
	@After
	public void teardown()
	{
		driver.quit();
	}


}
