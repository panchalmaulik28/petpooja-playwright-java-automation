package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class AddToCartPage {

	Page page;

	private Locator emptyCartMessageTxt;
	private Locator addToCartPageTitleTxt;
	private Locator subTotalAmountTxt;

	public AddToCartPage(Page page) {
		this.page = page;
		initLocator();
	}

	void initLocator() {
		emptyCartMessageTxt = page.locator("//div[contains(@class,'text-center emptycartimage')]/p");
		addToCartPageTitleTxt = page.locator("//p[contains(@class,'heading lead')]");

	}

	public String getEmptyCartMessage() {
		return emptyCartMessageTxt.textContent().trim();
	}

	public String getAddToCartTitle() {
		return addToCartPageTitleTxt.textContent().trim();
	}

}