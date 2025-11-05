package stepDefinations;

//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.When;
import pageObjects.CategoriesLocatorPage;
import pageObjects.ProductDescriptionLocatorPage;
import pageObjects.ShopLandingloactorPage;
import utils.TextContext;

public class AddmoreProducts {
	TextContext testcontext;
	CategoriesLocatorPage categoriesLocatorPage;
	ProductDescriptionLocatorPage productDescriptionLocatorPage;
	ShopLandingloactorPage shopLandingloactorPage;
	List<String> itemname = new ArrayList<String>();
	List<String> itemPrice = new ArrayList<String>();
	List<String> itemDesc = new ArrayList<String>();
	String[] produts = {"HTC One M9","Samsung galaxy s6","MacBook Pro" };

	public AddmoreProducts(TextContext testcontext) {
		this.testcontext = testcontext;
		categoriesLocatorPage = testcontext.pageObjectManager.getCatogoriesLocatorObject();
		productDescriptionLocatorPage = testcontext.pageObjectManager.getProductDescLocatorObject();
		shopLandingloactorPage = testcontext.pageObjectManager.getShopLandingloactorObject();
	}

	@When("the user select any product in the list of items displayed")
	public void the_user_select_any_product_in_the_list_of_items_displayed() throws InterruptedException {
		List<String> p = Arrays.asList(produts);
		for (int i = 0; i < p.size(); i++) {

			for (int j = 0; j < categoriesLocatorPage.getItemname().size(); j++) {

				if (categoriesLocatorPage.getItemname().get(j).getText().equalsIgnoreCase(p.get(i))) {
					System.out.println(categoriesLocatorPage.getItemname().get(j).getText());
					itemname.add(categoriesLocatorPage.getItemname().get(j).getText());
					itemPrice.add(categoriesLocatorPage.getItemCost().get(j).getText());
					itemDesc.add(categoriesLocatorPage.getItemDesc().get(j).getText());
					categoriesLocatorPage.getItemImg().get(j).click();
					testcontext.testbase.wait
							.until(ExpectedConditions.visibilityOf(productDescriptionLocatorPage.getAddtoCartBtn()));
					productDescriptionLocatorPage.getAddtoCartBtn().click();
					testcontext.testbase.wait.until(ExpectedConditions.alertIsPresent());
					Assert.assertEquals(testcontext.reusableMethods.alerts(), "Product added");
					shopLandingloactorPage.getHomeLink().click();
			//break;

				}
			}
		}
					shopLandingloactorPage.getNextink().click();
					Thread.sleep(1000);
					for (int i = 0; i < p.size(); i++) {
					for (int j = 0; j < categoriesLocatorPage.getItemname().size(); j++) {
						
					while(categoriesLocatorPage.getItemname().get(j).getText().equalsIgnoreCase(p.get(i))) {
						itemname.add(categoriesLocatorPage.getItemname().get(j).getText());
						itemPrice.add(categoriesLocatorPage.getItemCost().get(j).getText());
						itemDesc.add(categoriesLocatorPage.getItemDesc().get(j).getText());
						categoriesLocatorPage.getItemname().get(j).click();
						testcontext.testbase.wait
								.until(ExpectedConditions.visibilityOf(productDescriptionLocatorPage.getAddtoCartBtn()));
						productDescriptionLocatorPage.getAddtoCartBtn().click();
						testcontext.testbase.wait.until(ExpectedConditions.alertIsPresent());
						Assert.assertEquals(testcontext.reusableMethods.alerts(), "Product added");
						shopLandingloactorPage.getHomeLink().click();
						break;
					}
				}
				

			}
		}
	}

	// System.out.println(itemDesc);
	// shopLandingloactorPage.getCartLink().click();

