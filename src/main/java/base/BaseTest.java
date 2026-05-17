package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.microsoft.playwright.Page;

import factory.PlaywrightFactory;

public class BaseTest {

	PlaywrightFactory pf;
	protected static Page page;
	
	@BeforeMethod
	public void setup() {
		pf = new PlaywrightFactory();
		page = pf.initBrowser();
	}

	@AfterMethod
	public void shutDown() {
		pf.tearDown();
	}
}
