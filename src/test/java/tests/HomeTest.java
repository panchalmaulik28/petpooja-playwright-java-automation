package tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import base.BaseTest;
import components.HomeComponent;
import pages.HomePage;

public class HomeTest extends BaseTest {
	HomePage homePage;
	HomeComponent homeComponent;

	@Test(priority = 0)
	public void shouldOpenDeliveryPreferencesPopupWhenClickOnOrderForLater() {
		homePage = new HomePage(page);
		homeComponent = new HomeComponent(page);

		homePage.shouldOpenDeliveryPreferencesPopupWhenClickOnOrderForLater("Ahmedabad", "ALL","Ahmedabad-VasimShaikh-Demo");

		String actualTitle = homeComponent.getDeliveryPreferencesPopupTitle();

		assertEquals(actualTitle, "Delivery preferences");
	}

	@Test(priority = 1)
	public void shouldRedirectToMenuPageWhenOrderNowClick() {
		homePage = new HomePage(page);
		homePage.shouldRedirectToMenuPageWhenOrderNowClick("Ahmedabad", "ALL", "Ahmedabad-VasimShaikh-Demo");
		assertEquals(page.url(), "https://demo.petpooja.com/orders/menu");
	}

}
