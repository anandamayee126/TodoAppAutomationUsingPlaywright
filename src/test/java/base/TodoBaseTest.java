package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import utils.TodoExtentManager;
import utils.TodoScreenshotUtil;


public class TodoBaseTest {
	protected Playwright playwright;
	protected Browser browser;
	protected Page page;
	protected ExtentReports extent;
	protected ExtentTest test;

	@BeforeMethod
	public void setUp(Method method) {
		extent= TodoExtentManager.getInstance();
		test=extent.createTest(method.getName());
		
		playwright= Playwright.create();
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		page = browser.newPage();
		page.navigate("https://todomvc.com/");
		
	}
	
	@AfterMethod
	public void tearDown(ITestResult result) {
		// Reporting logic
		if (result.getStatus() == ITestResult.FAILURE) {
		    test.fail(result.getThrowable());
		    String screenshotPath = TodoScreenshotUtil.takeScreenshot(page, result.getName());
		    test.addScreenCaptureFromBase64String(screenshotPath);
		} else if (result.getStatus() == ITestResult.SUCCESS) {
		    test.pass("Test passed");
		} else {
		    test.skip("Test skipped");
		}
		extent.flush();
//		if(browser!=null)
//			browser.close();
//		if(playwright!=null)
//			playwright.close();
	}
}
