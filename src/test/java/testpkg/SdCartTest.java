package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.SauceBseClass;

public class SdCartTest extends SauceBseClass {
	@Test
	public void testcartclick() throws InterruptedException
	{
		test=extent.createTest("cartclicktest");//report generation
		sdcart.cartclick();
		Thread.sleep(1000);
	}
	
	@Test
	 public void Carttextverify()
	 {
		test=extent.createTest("Carttextverifytest");//report generation
		 boolean visible = sdcart.YourcartVisible();

		    System.out.println("Your Cart  visible: " + visible);

		    Assert.assertTrue(visible, "Your Cart text is NOT visible!");
		}
	
}

