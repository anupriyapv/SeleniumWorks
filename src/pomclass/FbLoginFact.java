package pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginFact {
	
	WebDriver driver;
	
	//obj repository with page factory
	@FindBy(id="email")
	WebElement fbmail;	//WebElement fbmail=driver.findElement(id="email");
	
	@FindBy(id="pass")WebElement fbpass;
	@FindBy(name="login")WebElement fblog;
	
	public FbLoginFact(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);	//initialize web elements
		
	}
	
	public void setvalues(String email, String password)
	{
		fbmail.sendKeys(email);
		fbpass.sendKeys(password);
	}
	
	public void login()
	{
		fblog.click();
	}

}
