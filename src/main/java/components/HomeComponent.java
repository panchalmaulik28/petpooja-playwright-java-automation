package components;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomeComponent {
	Page page;

	private Locator cityDD;
	private Locator locationDD;
	private Locator storeDD;
	private Locator deliveryRadio;
	private Locator pickUpRadio;
	private Locator eatInRadio;
	private Locator orderForLaterBtn;
	private Locator orderNowBtn;
	private Locator deliveryPreferencePopupTitle;

	public HomeComponent(Page page) {
		this.page = page;
		initLocator();
	}

	private void initLocator() {
		cityDD = page.locator("//select[@id='cityselection']");
		locationDD = page.locator("//select[@id='locationselection']");
		storeDD = page.locator("//select[@id='branchselection']");
		deliveryRadio = page.locator("//div[contains(@class,'deliveryprefdiv')]/div[1]");
		pickUpRadio = page.locator("//div[contains(@class,'deliveryprefdiv')]/div[2]");
		eatInRadio = page.locator("//div[contains(@class,'deliveryprefdiv')]/div[3]");
		orderForLaterBtn = page.locator("//button[@id='ordernowbtnadvance']");
		orderNowBtn = page.locator("//button[@id='ordernowbtn']");
		deliveryPreferencePopupTitle = page.locator("//h4[@class='modal-title']");
	}

	public void selectCity(String cityName) {
		cityDD.click();
		cityDD.selectOption(cityName);
	}

	public void selectLocation(String locationName) {
		locationDD.click();
		locationDD.selectOption(locationName);
	}

	public void selectStore(String storeName) {
		storeDD.click();
		storeDD.selectOption(storeName);
	}

	public void clickOnDeliveryRadio() {
		deliveryRadio.click();
	}

	public void clickOnPickUpRadio() {
		pickUpRadio.click();
	}

	public void clickOnEatInRadio() {
		eatInRadio.click();
	}

	public void clickOnOrderForLateBtn() {
		orderForLaterBtn.click();
	}

	public void clickOnOrderNowBtn() {
		orderNowBtn.click();
	}

	public String getDeliveryPreferencesPopupTitle() {
		return deliveryPreferencePopupTitle.textContent();
	}

}
