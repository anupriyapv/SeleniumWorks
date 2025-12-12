package testngpkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamsPgm3 {
	
	ChromeDriver driver;
	
	@BeforeTest
	public void setup() {
		driver=new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
		driver.manage().window().maximize();
	}
	
	@Parameters({"Username","Password"})
	@Test
	public void login(String Username,String Password) {
		System.out.println(Username);
		System.out.println(Password);
		
		WebElement user=driver.findElement(By.id("ulogin"));
		user.sendKeys(Username);
		
		WebElement pass=driver.findElement(By.id("upass"));
		pass.sendKeys(Password);
		
		WebElement log=driver.findElement(By.id("sub_logbtn"));
		log.click();
	}


}
