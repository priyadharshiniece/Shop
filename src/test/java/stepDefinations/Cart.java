package stepDefinations;

//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartLocatorPage;
import pageObjects.CategoriesLocatorPage;
import pageObjects.ProductDescriptionLocatorPage;
import pageObjects.ShopLandingloactorPage;
import utils.TextContext;

public class Cart {
	TextContext testcontext;
	CategoriesLocatorPage categoriesLocatorPage;
	ProductDescriptionLocatorPage productDescriptionLocatorPage;
	ShopLandingloactorPage shopLandingloactorPage;
	CartLocatorPage cartLocatorPage;
	int totalitems;
	static int totalCount = 0;
	int itemCost = 0;
	int totalcountAfterdeletion;
	int actualCount = 0;
	static int itemPrice;
	int totalAmt=0;

	public Cart(TextContext testcontext) {
		this.testcontext = testcontext;
		categoriesLocatorPage = testcontext.pageObjectManager.getCatogoriesLocatorObject();
		productDescriptionLocatorPage = testcontext.pageObjectManager.getProductDescLocatorObject();
		shopLandingloactorPage = testcontext.pageObjectManager.getShopLandingloactorObject();
		cartLocatorPage = testcontext.pageObjectManager.getCartLocatorPage();
	}

	@Then("the items added from the landing page should match the items in cart page")
	public void the_items_added_from_the_landing_page_should_match_the_items_in_cart() {
		shopLandingloactorPage.getCartLink().click();
		testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(cartLocatorPage.getTotalCount()));
		totalitems = cartLocatorPage.getItemNames().size();
		for (int i = 0; i < totalitems; i++) {
			if (cartLocatorPage.getItemNames().get(i).getText().equalsIgnoreCase(Categories.itemname)) {
				itemPrice = Integer.parseInt(cartLocatorPage.getItemPrice().get(i).getText());
				totalAmt = totalAmt+itemPrice;
				Assert.assertEquals( Integer.parseInt(cartLocatorPage.getTotalCount().getText()),totalAmt);
			}
		}
	}

	@When("the user click on delete button for any {string}")
	public void the_user_click_on_delete_button_for_any(String product) throws InterruptedException {

		String count = cartLocatorPage.getTotalCount().getText();
		System.out.println(count);

		totalCount = Integer.parseInt(count);
		for (int i = 0; i < cartLocatorPage.getItemNames().size(); i++) {
			System.out.println(totalitems);
			if (cartLocatorPage.getItemNames().get(i).getText().equalsIgnoreCase(product)) {
				itemCost = Integer.parseInt(count);
				System.out.println(itemCost);
				Thread.sleep(1000);
				cartLocatorPage.deleteItem().get(i).click();
				break;
			}
		}
		totalcountAfterdeletion = Integer.parseInt(cartLocatorPage.getTotalCount().getText());
		System.out.println(totalcountAfterdeletion);
	}

	@Then("the selected {string} should be deleted")
	public void the_selected_should_be_deleted(String product) throws InterruptedException {

		actualCount = totalCount - itemCost;

		if (actualCount == 0) {
			Thread.sleep(2000);
			Assert.assertEquals(cartLocatorPage.getTotalCount().isDisplayed(), false);
		} else {

			Assert.assertEquals(totalcountAfterdeletion, actualCount);
		}

	}
}
