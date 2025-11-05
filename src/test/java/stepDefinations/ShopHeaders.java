package stepDefinations;

//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertTrue;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartLocatorPage;
import pageObjects.CategoriesLocatorPage;
import pageObjects.ShopLandingloactorPage;
import utils.TextContext;

public class ShopHeaders {

	TextContext testcontext;
	ShopLandingloactorPage landingpageObject;
	CategoriesLocatorPage categoriesLocatorPage;
	CartLocatorPage cartLocatorPage;
	public ShopHeaders(TextContext testcontext) {

		this.testcontext = testcontext;
		landingpageObject = testcontext.pageObjectManager.getShopLandingloactorObject();
		categoriesLocatorPage = testcontext.pageObjectManager.getCatogoriesLocatorObject();
		cartLocatorPage = testcontext.pageObjectManager.getCartLocatorPage();
	}

	@Given("user is on Shop Landing Page")
	public void user_is_on_shop_landing_page() throws IOException {

	}

	@When("user clicks the {string} button")
	public void user_clicks_the_button(String link) {

		if (link.equalsIgnoreCase("Contact")) {
			landingpageObject.getContactLink().click();
		} else if (link.equalsIgnoreCase("About Us")) {
			landingpageObject.getAboutUsLink().click();
		} else if (link.equalsIgnoreCase("cart")) {
			landingpageObject.getCartLink().click();
		} else if (link.equalsIgnoreCase("Login")) {
			landingpageObject.getLoginLink().click();
		} else if (link.equalsIgnoreCase("sign up")) {
			landingpageObject.getSignupLink().click();
		} else if (link.equalsIgnoreCase("Home")) {
			landingpageObject.getHomeLink().click();
		}

	}

	@Then("dialogbox opens with the title {string}")
	public void dialogbox_opens_with_the_title(String text) {

		if (text.equalsIgnoreCase("New message")) {
			testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(landingpageObject.getContactTitle()));
			Assert.assertEquals(landingpageObject.getContactTitle().getText(), text);
		} else if (text.equalsIgnoreCase("About us")) {
			testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(landingpageObject.getAboutUsTitle()));
			Assert.assertEquals(landingpageObject.getAboutUsTitle().getText(), text);
		} else if (text.equalsIgnoreCase("Login")) {
			testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(landingpageObject.getLoginTitle()));
			Assert.assertEquals(landingpageObject.getLoginTitle().getText(), text);
		} else if (text.equalsIgnoreCase("sign up")) {
			testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(landingpageObject.getSigupTitle()));
			Assert.assertEquals(landingpageObject.getSigupTitle().getText(), text);
		}
	}

	@Then("user is able to enter {string} {string} and {string}")
	public void user_is_able_to_enter_and(String email, String name, String message) {

		landingpageObject.setEmail(email);
		landingpageObject.setName(name);
		landingpageObject.setMessage(message);
		landingpageObject.clickSendMsgBtn();

	}

	@Then("verifies the {string}")
	public void verifies_the(String expectedMsg) {

		Alert alert = testcontext.testbase.driver.switchTo().alert();
		String actualMsg = alert.getText();
		alert.accept();
		Assert.assertEquals(expectedMsg, actualMsg);
	}

	@Then("user is able to close the {string} dialog box")
	public void user_is_able_to_close_the_dialog_box(String text) {
		if (text.equalsIgnoreCase("About us")) {
			landingpageObject.clickCloseBtn();
		} else if (text.equalsIgnoreCase("Login")) {
			landingpageObject.clickLoginCloseBtn();
		} else if (text.equalsIgnoreCase("Sign up")) {
			landingpageObject.clickSingupCloseBtn();
		}
	}

	@Then("{string} page should be displayed")
	public void page_should_be_displayed(String text) {

		if (text.equalsIgnoreCase("Products")) {
			Assert.assertEquals(cartLocatorPage.getProductslabel(), text);
		} else if (text.equalsIgnoreCase("Products Store")) {
			Assert.assertEquals(landingpageObject.getProductStorelabel(), text);
		}
	}

	@Then("user is able to see {string} button")
	public void user_is_able_to_see_button(String btn) {
		Assert.assertEquals(cartLocatorPage.clickPlaceOrdBtn().getText(), btn);
	}

	@Then("user is able to see categories button")
	public void user_is_able_to_see_categories_button() {
		Assert.assertTrue(categoriesLocatorPage.getCategories().isDisplayed());
	}

}
