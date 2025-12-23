package basepkg;



import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.SauceHomePage;
import pagepkg.SaucePageClass;
import pagepkg.SdCartPage;
import pagepkg.SdCheckoutPage;



public class SauceBseClass {

	public static WebDriver driver;
	public static SaucePageClass sdlogin;
	public static SauceHomePage sdhome;
	public static SdCartPage sdcart;
	public static SdCheckoutPage sdcheck;
	public static ExtentSparkReporter reporter;//..report generation
	public static ExtentTest test;
	public static ExtentReports extent;//...
	
	
	@BeforeTest
	 
	public void setup() {
		reporter=new ExtentSparkReporter("./Reports/myreport1.html");//report generation..
		reporter.config().setDocumentTitle("AutomationReport");
		reporter.config().setReportName("functionaltest");
		reporter.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("os", "windows11");
		extent.setSystemInfo("testername", "anjana");
		extent.setSystemInfo("Browsername", "chrome");//...report generation 
		
		driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
		
	}
	
	@BeforeMethod
	
	public void beforemthd()
	//public void beforemthd(Method mthd){  test=extent.createTest(method.getname());}......instead use separately in test classes.
	
	{
		
		sdlogin = new SaucePageClass(driver);
		sdhome= new SauceHomePage(driver);
		sdcart = new SdCartPage(driver);
		sdcheck = new SdCheckoutPage(driver);
	}
	//report generation...
	@AfterMethod
	
	public void browserclose(ITestResult result)throws IOException{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,"test case failes is"+result.getName());
			test.log(Status.FAIL,"test case failes is "+result.getThrowable());
			
			
			//..screenshot
			//String screenshotpath=screenshotMethod(driver, result.getName());
			//test.addScreenCaptureFromPath(screenshotpath);
			//..
			
			}else if(result.getStatus()==ITestResult.SKIP) {
				test.log(Status.SKIP,"test case skipped is"+result.getName());
				}
			else if (result.getStatus()==ITestResult.SUCCESS);{
					test.log(Status.PASS,"testcase passed is "+result.getName());
					String screenshotpath=screenshotMethod(driver, result.getName());
					test.addScreenCaptureFromPath(screenshotpath);
					//..report generation
				}
				
	}
	
	//screenshot..
	public static String screenshotMethod(WebDriver driver, String screenshotname )throws IOException{
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destination="./Screenshot/"+screenshotname+".jpeg";
		FileHandler.copy(src, new File(destination));
		
		return destination;
	}
	//..
	
	
	@AfterTest
	public void finishtest() {
		extent.flush();//report generation
	}


}