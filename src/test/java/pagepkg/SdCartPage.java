package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SdCartPage {
		WebDriver driver;
	
	
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a")
	WebElement cartbutton;
	
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")
	WebElement Ctitle;
	
	
	
	public SdCartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void cartclick() 
	
	{
		cartbutton.click();
	
	
	}
	
	public boolean YourcartVisible() 
	{
		return Ctitle.isDisplayed(); 
		
	
	}
	
	


}
