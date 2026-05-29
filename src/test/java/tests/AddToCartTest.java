package tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.AddToCartPage;
import pages.HomePage;
import pages.MenuPage;

public class AddToCartTest extends BaseTest {

	AddToCartPage addToCartPage;
	HomePage homePage;
	MenuPage menuPage;
	
	@Test
	public void verifyEmptyCartMessage() {
		addToCartPage = new AddToCartPage(page);
		homePage = new HomePage(page);
		menuPage = new MenuPage(page);
		
		homePage.shouldRedirectToMenuPageWhenOrderNowClick("Ahmedabad", "ALL", "Ahmedabad-VasimShaikh-Demo");
		assertEquals(page.url(), "https://demo.petpooja.com/orders/menu");
		
		menuPage.clickOnAddToCartBtn();
		String title = addToCartPage.getAddToCartTitle();
		assertEquals(title, "Your order summary");
		
		String actualMessage = addToCartPage.getEmptyCartMessage();
		assertEquals(actualMessage, "Plates look best with food on it. Go, grab 'em all");
	}
}
