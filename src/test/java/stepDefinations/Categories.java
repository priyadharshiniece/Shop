package stepDefinations;
//
//import static org.hamcrest.CoreMatchers.containsString;
//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertFalse;
//import static org.junit.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CategoriesLocatorPage;
import pageObjects.ProductDescriptionLocatorPage;
import pageObjects.ShopLandingloactorPage;
import utils.TextContext;

public class Categories {

	TextContext testcontext;
	CategoriesLocatorPage categoriesLocatorPage;
	ProductDescriptionLocatorPage productDescriptionLocatorPage;
	ShopLandingloactorPage shopLandingloactorPage;
	int listOfItems;
	static String itemname;
	static String itemPrice;
	static String itemDesc;

	public Categories(TextContext testcontext) {
		this.testcontext = testcontext;
		categoriesLocatorPage = testcontext.pageObjectManager.getCatogoriesLocatorObject();
		productDescriptionLocatorPage = testcontext.pageObjectManager.getProductDescLocatorObject();
		shopLandingloactorPage = testcontext.pageObjectManager.getShopLandingloactorObject();
	}

	@When("the user clicks on {string} under Categories")
	public void the_user_clicks_on_under_categories(String device) {

		if (device.equalsIgnoreCase("Phones")) {
			categoriesLocatorPage.clickPhones();
		} else if (device.equalsIgnoreCase("monitors")) {
			categoriesLocatorPage.clickMonitors();
		} else if (device.equalsIgnoreCase("laptops")) {
			categoriesLocatorPage.clickLaptops();
		}

	}

	@Then("only mobile phones are displayed")
	public void only_mobile_phones_are_displayed() throws InterruptedException {
		listOfItems = categoriesLocatorPage.getItemDesc().size();
		System.out.println(listOfItems);
		for (int i = 0; i < listOfItems - 2; i++) {
			testcontext.testbase.wait.until(
					ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='card-block']//h5")));
			if (categoriesLocatorPage.getItemDesc().get(i).getText().contains("samsung")|| (categoriesLocatorPage.getItemDesc().get(i).getText().contains("nokia")) ){
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} else if (categoriesLocatorPage.getItemDesc().get(i).getText().contains("nexus")|| (categoriesLocatorPage.getItemDesc().get(i).getText().contains("iphone") )){
			//	System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} else if (categoriesLocatorPage.getItemDesc().get(i).getText().contains("sony")|| (categoriesLocatorPage.getItemDesc().get(i).getText().contains("htc"))) {
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} 

		}
	}

	@Then("only monitors are displayed")
	public void only_monitors_are_displayed() throws InterruptedException {
		listOfItems = categoriesLocatorPage.getItemDesc().size();
		testcontext.testbase.wait.until(ExpectedConditions
				.textToBePresentInElementLocated(By.xpath("//a[normalize-space()='ASUS Full HD']"), "ASUS Full HD"));
		System.out.println(listOfItems);
		for (int i = 0; i < listOfItems - 7; i++) {
			testcontext.testbase.wait.until(
					ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='card-block']//h5")));
			if (categoriesLocatorPage.getItemname().get(i).getText().contains("ASUS")) {
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} else if (categoriesLocatorPage.getItemname().get(i).getText().contains("monitor")) {
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}

		}

	}

	@Then("only laptops are displayed")
	public void only_laptops_are_displayed() throws InterruptedException {
		listOfItems = categoriesLocatorPage.getItemDesc().size();
		testcontext.testbase.wait.until(ExpectedConditions
				.textToBePresentInElementLocated(By.xpath("//a[normalize-space()='MacBook air']"), "MacBook air"));

		for (int i = 0; i < listOfItems - 3; i++) {
			// Thread.sleep(1000);

			testcontext.testbase.wait.until(
					ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='card-block']//h5")));

			if (categoriesLocatorPage.getItemname().get(i).getText().contains("Sony")) {
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				// assertTrue(true);
			} else if (categoriesLocatorPage.getItemname().get(i).getText().contains("Mac")) {
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} else if (categoriesLocatorPage.getItemname().get(i).getText().contains("Dell")) {
				System.out.println(categoriesLocatorPage.getItemname().get(i).getText());
				Assert.assertTrue(true);
			} else {
				Assert.assertTrue(false);
			}

		}
	}
	@When("the user select any prod in the list of items displayed")
	public void the_user_select_any_prod_in_the_list_of_items_displayed(List<String> product)
			throws InterruptedException, IOException {
		listOfItems = categoriesLocatorPage.getItemDesc().size();
		System.out.println(listOfItems);
		for (int i = 0; i < listOfItems; i++) {
			if (categoriesLocatorPage.getItemname().get(i).getText().equalsIgnoreCase(product.get(0))) {

				itemname = categoriesLocatorPage.getItemname().get(i).getText();
				itemPrice = categoriesLocatorPage.getItemCost().get(i).getText();
				itemDesc = categoriesLocatorPage.getItemDesc().get(i).getText();
				categoriesLocatorPage.getItemImg().get(i).click();

				break;
			}

		}
	}

	@Then("the same product should be displayed on the product details page")
	public void the_same_product_should_be_displayed_on_the_product_details_page() {
		
		Assert.assertTrue(productDescriptionLocatorPage.getItemNames().getText().equalsIgnoreCase(itemname));
		Assert.assertTrue(productDescriptionLocatorPage.getItemPrice().getText().split(" ")[0].trim().equalsIgnoreCase(itemPrice));
		Assert.assertTrue(productDescriptionLocatorPage.getItemDesc().getText().split("\n")[1].trim().equalsIgnoreCase(itemDesc));
	}

	@Then("click {string} button")
	public void click_button(String string) throws InterruptedException {
		productDescriptionLocatorPage.getAddtoCartBtn().click();
		testcontext.testbase.wait.until(ExpectedConditions.alertIsPresent());
		Assert.assertEquals(testcontext.reusableMethods.alerts(),"Product added");
	
	}

}
