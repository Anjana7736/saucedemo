package testpkg;

import org.testng.annotations.Test;

import basepkg.SauceBseClass;


public class SauceTestClass extends SauceBseClass{
	@Test
	public void Sdlogintest() throws Exception {

		test=extent.createTest("ValidLoginTest");//report generation
		sdlogin.sendvalues("standard_user", "secret_sauce");
        sdlogin.loginclick();
        Thread.sleep(2000);
    }

}
