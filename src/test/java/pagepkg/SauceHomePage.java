package pagepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class SauceHomePage {
WebDriver driver;
	
	
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[1]/div[2]/div")
	WebElement title;
	
	@FindBy(xpath = "//div[text()='Swag Labs']")
	WebElement sdtext;
	
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement dropdown;

	public SauceHomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	
			public boolean isSwagLabsVisible() {
		       
		        return sdtext.isDisplayed(); 
		    }
			
		
		
	
		public String hometitleverify ()
		{
			return driver.getTitle();
			
		}
		
		
		
		
		public void selectByIndex(int index) {
	        Select drop = new Select(dropdown);
	        drop.selectByIndex(index);
	    }
		
		
		public void AddtoCart() throws Exception 
		{
			List<WebElement> swagcart= driver.findElements(By.xpath("*//button[contains(text(),'Add to cart')]"));
			for (WebElement  btn: swagcart)
			{
				btn.click();
				Thread.sleep(1000);
				
			}
		
		}
}