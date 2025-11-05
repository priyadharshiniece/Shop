package stepDefinations;

//import static org.junit.Assert.assertEquals;
//import static org.junit.Assert.assertTrue;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.ShopLandingloactorPage;
import utils.TextContext;

public class SingupandLogin {

	TextContext testcontext;
	ShopLandingloactorPage landingPageObject;

	public SingupandLogin(TextContext testcontext) {
		this.testcontext = testcontext;
		landingPageObject = testcontext.pageObjectManager.getShopLandingloactorObject();
	}

	/*
	 * public String alerts() { Alert alert =
	 * landingPageObject.driver.switchTo().alert(); String msg = alert.getText();
	 * System.out.println(msg); return msg; }
	 */

	@When("User clicks on {string} button")
	public void user_clicks_on_button(String btn) {
		if (btn.equalsIgnoreCase("Signup")) {
			landingPageObject.clickSigUpBtn();
		}else if (btn.equalsIgnoreCase("Login")) {
			landingPageObject.clickLoginBtn();
		}else if (btn.equalsIgnoreCase("logout")) {
			testcontext.testbase.wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#nameofuser")));
			landingPageObject.clickLogoutBtn();
		}
	}

	@Then("the message {string}")
	public void the_message(String msg) throws InterruptedException {
			testcontext.testbase.wait.until(ExpectedConditions.alertIsPresent());
			Assert.assertEquals(testcontext.reusableMethods.alerts(), msg);
	}

	@When("user enters valid {string} in the {string} textbox")
	public void user_enters_valid_in_the_textbox(String text, String string)  {
		
		if (string.equalsIgnoreCase("username")) {
			landingPageObject.setUserName(text);
		} else if (string.equalsIgnoreCase("password")) {
			landingPageObject.setPwd(text);
		}
		else if(string.equalsIgnoreCase("Loginusername")) {
			landingPageObject.setloginUserName(text);
		} else if (string.equalsIgnoreCase("Loginpassword")) {
			landingPageObject.setloginPwd(text);
		}
	}

	@When("user enters already existing {string} and {string}")
	public void user_enters_already_existing_and(String userName, String pswd) {
		landingPageObject.setUserName(userName);
		landingPageObject.setPwd(pswd);
	}


@Then("{string} is displayed")
public void is_displayed(String uesrname) {
	testcontext.testbase.wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#nameofuser")));
	Assert.assertEquals(uesrname,landingPageObject.getAfterLoginUsername());
	}

	@Then("user should be logged out sucessfully")
	public void user_should_be_logged_out_sucessfully() {
		Assert.assertTrue(landingPageObject.getLoginLink().isDisplayed());
	}


	
}
