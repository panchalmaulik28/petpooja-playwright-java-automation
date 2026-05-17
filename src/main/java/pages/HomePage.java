package pages;

import com.microsoft.playwright.Page;

import components.HomeComponent;

public class HomePage {

	Page page;
	HomeComponent homeComponent;

	public HomePage(Page page) {
		this.page = page;
		homeComponent = new HomeComponent(page);
	}

	public void shouldRedirectToMenuPageWhenOrderNowClick(String city, String location, String store) {
		homeComponent.selectCity(city);
		homeComponent.selectLocation(location);
		homeComponent.selectStore(store);
		homeComponent.clickOnPickUpRadio();
		homeComponent.clickOnOrderNowBtn();
		page.waitForURL("https://demo.petpooja.com/orders/menu");
	}

	public void shouldOpenDeliveryPreferencesPopupWhenClickOnOrderForLater(String city, String location, String store) {
		homeComponent.selectCity("Ahmedabad");
		homeComponent.selectLocation("ALL");
		homeComponent.selectStore("Ahmedabad-VasimShaikh-Demo");
		homeComponent.clickOnDeliveryRadio();
		homeComponent.clickOnOrderForLateBtn();
	}

}