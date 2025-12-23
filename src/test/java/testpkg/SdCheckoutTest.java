	
package testpkg;

import org.testng.annotations.Test;

import basepkg.SauceBseClass;

public class SdCheckoutTest extends SauceBseClass{

	@Test(priority=1)
	public void testCheckout()
	{
		test=extent.createTest("testcheckouttest");
		sdcheck.CheckoutClick();
	}

	
	@Test(priority=2)
	
	public void Checkouttest() throws Exception {

		test=extent.createTest("cheoutetst");//report generation
		sdcheck.sentvalues("Anjana", "p","12345");
        Thread.sleep(2000);
	}
	
	
	@Test(priority=3)
	
	public void continuebuttonclicktest() throws InterruptedException
	{
		test=extent.createTest("continuebuttonclicktest");//report generation
		sdcheck.Continueclick();
		Thread.sleep(1000);
	}
	
	@Test(priority=4)
	
	public void finishbuttonclicktest() throws InterruptedException
	{
		test=extent.createTest("fifnishbuttontest");//report generation
		sdcheck.Finishclick();
		Thread.sleep(1000);
	}
	
@Test(priority=5)
	
	public void backhomebuttonclicktest() throws InterruptedException
	{
	test=extent.createTest("backhomebuttontest");//report generation
		sdcheck.Backhomeclick();
		Thread.sleep(1000);
	}
}
