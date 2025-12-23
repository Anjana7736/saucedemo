package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.SauceBseClass;

public class SauceHomeTest extends SauceBseClass{
	@Test(priority=1)
    public void verifyHomePageTitle() {
		test=extent.createTest("Homepagetitletest");
        String expectedTitle = "Swag Labs";
        String actualTitle = sdhome.hometitleverify();
        Assert.assertEquals(actualTitle, expectedTitle, "Home page title mismatch!");
       
    }
 
 @Test(priority=2)
 public void textverify()
 {
	 test=extent.createTest("textverifytest");//report generation
	 boolean visible = sdhome.isSwagLabsVisible();

	    System.out.println("Swag Labs visible: " + visible);

	    Assert.assertTrue(visible, "Swag Labs text is NOT visible!");
	}
 
 @Test(priority=3)
 public void DropdownList() throws Exception
 {
	 test=extent.createTest("Dropdowntest");//report generation
	 sdhome.selectByIndex(2);
	 Thread.sleep(1000);
	
 }
 
 @Test(priority=4)
 public void AddAlltocart() throws Exception
 {
	 test=extent.createTest("addtocarttest");//report generation
	 sdhome.AddtoCart();
	 Thread.sleep(1000);
	
 }
 
 
	
}
