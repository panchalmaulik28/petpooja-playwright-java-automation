package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class MenuPage {

	Page page;
	AddToCartPage addToCartPage;

	Locator addToCartBtn;

	public MenuPage(Page page) {
		this.page = page;
		initLocator();
		addToCartPage = new AddToCartPage(page);
	}

	private void initLocator() {
		addToCartBtn = page.locator("//a[contains(@class,'cartbtnlink')]");
	}

	public void clickOnAddToCartBtn() {
		addToCartBtn.click();		
	}
}
