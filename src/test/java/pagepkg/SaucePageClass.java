package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SaucePageClass {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"user-name\"]")
	WebElement username ;
	
	@FindBy(xpath = "//*[@id=\"password\"]")
	WebElement password;
	
	@FindBy(xpath = "//*[@id=\"login-button\"]")
	WebElement loginbutton;

	
			
			public SaucePageClass(WebDriver driver) {
			this.driver = driver;
			PageFactory.initElements(driver,this);
}
			
			public void sendvalues(String usname,String pass) 
			
			{
				username.sendKeys(usname);
				password.sendKeys(pass);
			}
			
		public void loginclick() 
				
			{
				loginbutton.click();
			
		}
}