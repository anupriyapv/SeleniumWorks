package pomclass;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Keralaprologin {
	
	WebDriver driver;
	
	//obj repository without page factory
	By ulogin=By.id("ulogin");
	By upass=By.id("upass");
	By sub_logbtn=By.id("sub_logbtn");
	
	//constructor - used to get browser details form test class
	public Keralaprologin(WebDriver driver) {
		this.driver=driver; //this value is assigned to the instance variable
	}
	public void setvalues(String username,String password) {
		
		driver.findElement(ulogin).sendKeys(username);
		driver.findElement(upass).sendKeys(password);
	}
	
	public void login() {
		driver.findElement(sub_logbtn).click();
	}


}
