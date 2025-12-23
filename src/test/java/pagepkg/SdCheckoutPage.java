package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SdCheckoutPage {

	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"checkout\"]")
	WebElement Checkoutbtn;
	
	@FindBy(xpath = "//*[@id=\"first-name\"]")
	WebElement Fname;
	
	@FindBy(xpath = "//*[@id=\"last-name\"]")
	WebElement Lname;
	
	@FindBy(xpath = "//*[@id=\"postal-code\"]")
	WebElement zipcode;
	
	@FindBy(xpath = "//*[@id=\"continue\"]")
	WebElement continuebtn;
	
	@FindBy(xpath = "//*[@id=\"finish\"]")
	WebElement finishbtn;
	
	@FindBy(xpath = "//*[@id=\"back-to-products\"]")
	WebElement backhome;
	
	public SdCheckoutPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}

	public void CheckoutClick()
	{
		Checkoutbtn.click();
	}

	public void sentvalues(String firstname, String lastname, String zcode) {
			
			Fname.sendKeys(firstname);
			Lname.sendKeys(lastname);
			zipcode.sendKeys(zcode);
		}
		
	
	public void Continueclick() 
			
		{
			continuebtn.click();
	
		}

	
	public void Finishclick()
	{
		finishbtn.click();
	}
	
	public void Backhomeclick()
	{
		backhome.click();
	}



}
