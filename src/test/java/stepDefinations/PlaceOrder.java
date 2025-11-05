package stepDefinations;

//import static org.junit.Assert.assertEquals;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartLocatorPage;
import pageObjects.PlaceOrderLocatorPage;
import utils.TextContext;

public class PlaceOrder {

	TextContext testcontext;
	PlaceOrderLocatorPage placeOrderLocatorPage;
	CartLocatorPage cartLocatorPage;
	String usrName;
	String Creditcard;

	public PlaceOrder(TextContext testcontext) {
		this.testcontext = testcontext;
		placeOrderLocatorPage = testcontext.pageObjectManager.getPlaceOrderLocatorObeject();
		cartLocatorPage = testcontext.pageObjectManager.getCartLocatorPage();
	}

	@When("the user click on place order button and place order dialogbox opens")
	public void the_user_click_on_place_order_button_and_place_order_dialogbox_open() {
		placeOrderLocatorPage.clickPlaceOrdrBtn();
		testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(placeOrderLocatorPage.getPlceOdrTitle()));
		Assert.assertEquals(placeOrderLocatorPage.getPlceOdrTitle().getText(), "Place order");
	}

	@Then("the user click on purchase button")
	public void the_user_click_on_purchase_button() {

		placeOrderLocatorPage.clickPurchaseBtn().click();

	}

	@Then("{string} message is displayed")
	public void message_is_displayed(String errorMesg) {
		testcontext.testbase.wait.until(ExpectedConditions.alertIsPresent());
		Assert.assertEquals(testcontext.reusableMethods.alerts(), errorMesg);
	}

	@Then("the user enters all details {string} {string} {string} {string} {string} excluding credit card")
	// public void the_user_enters_all_details_excluding_credit_card(String string,
	// String string2, String string3, String string4, String string5) {
	public void the_user_enters_all_details_excluding_credit_card(String name, String country, String city,
			String month, String year) {
		placeOrderLocatorPage.setName().sendKeys(name);
		placeOrderLocatorPage.setCountry().sendKeys(country);
		placeOrderLocatorPage.setCity().sendKeys(city);
		placeOrderLocatorPage.setMonth().sendKeys(month);
		placeOrderLocatorPage.setYear().sendKeys(year);

	}

	@Then("the user enters all details {string} {string} {string} {string} {string} excluding name")
	public void the_user_enters_all_details_excluding_name(String country, String city, String card, String month,
			String year) {

		placeOrderLocatorPage.setCountry().sendKeys(country);
		placeOrderLocatorPage.setCity().sendKeys(city);
		placeOrderLocatorPage.setCard().sendKeys(card);
		placeOrderLocatorPage.setMonth().sendKeys(month);
		placeOrderLocatorPage.setYear().sendKeys(year);
	}

	@Then("the user enters all details {string} {string} {string} {string} {string} {string}")
	public void the_user_enters_all_details(String name, String country, String city, String card, String month,
			String year) {

		usrName = name;
		Creditcard = card;
		placeOrderLocatorPage.setName().sendKeys(name);
		placeOrderLocatorPage.setCountry().sendKeys(country);
		placeOrderLocatorPage.setCity().sendKeys(city);
		placeOrderLocatorPage.setCard().sendKeys(card);
		placeOrderLocatorPage.setMonth().sendKeys(month);
		placeOrderLocatorPage.setYear().sendKeys(year);
	}

	@Then("{string} message should be dispalyed")
	public void message_should_be_dispalyed(String ExpectedMsg) {
		testcontext.testbase.wait.until(ExpectedConditions.visibilityOf(placeOrderLocatorPage.getSucessMsg()));
		Assert.assertEquals(placeOrderLocatorPage.getSucessMsg().getText(), ExpectedMsg);

	}

	@Then("name and card number which user entered should match")
	public void name_and_card_number_which_user_entered_should_match() {
		System.out.println(placeOrderLocatorPage.getSucessMsg().getText());
		System.out.println(cartLocatorPage.getTotalCount().getText());
		System.out.println(placeOrderLocatorPage.getMsgDetails().getText());
		System.out.println(usrName);
		System.out.println(Creditcard);
		String amnt = placeOrderLocatorPage.getMsgDetails().getText().split("\n")[1];
		String card = placeOrderLocatorPage.getMsgDetails().getText().split("\n")[2];
		String name = placeOrderLocatorPage.getMsgDetails().getText().split("\n")[3];
		System.out.println(card.split(":")[1].trim().split(" ")[0].trim());
		Assert.assertEquals(cartLocatorPage.getTotalCount().getText(), amnt.split(":")[1].trim().split(" ")[0].trim());
		Assert.assertEquals(Creditcard, card.split(":")[1].trim().split(" ")[0].trim());
		Assert.assertEquals(usrName, name.split(":")[1].trim().split(" ")[0].trim());
		placeOrderLocatorPage.clickOkBtn().click();
	
	}
}
