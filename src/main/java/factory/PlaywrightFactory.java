package factory;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;

import utiles.ConfigReader;

public class PlaywrightFactory {

	Playwright pf;
	Browser browser;
	BrowserContext bc;
	Page page;

	public Page initBrowser() {
		String URL = ConfigReader.getKeyValue("url");
		String browsers = ConfigReader.getKeyValue("browser");

		pf = Playwright.create();

		if (browsers.equals("chrome")) {
			browser = pf.chromium().launch(new LaunchOptions().setHeadless(false));
		} else if (browsers.equals("webkit")) {
			browser = pf.webkit().launch(new LaunchOptions().setHeadless(false));
		} else {
			System.out.println("Wrong Browser..!");
		}
		bc = browser.newContext();
		page = bc.newPage();
		page.navigate(URL);
		//page.waitForLoadState(LoadState.LOAD);
		return page;
	}

	public void tearDown() {
		if (page != null) {
			page.close();
		}
		if (bc != null) {
			bc.close();
		}
		if (browser != null) {
			browser.close();
		}
		if (pf != null) {
			pf.close();
		}
	}
}
