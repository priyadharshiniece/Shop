package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PlaceOrderLocatorPage {
	public WebDriver driver;

	public PlaceOrderLocatorPage(WebDriver driver) {
		this.driver = driver;
	}

	By placeOrdrBtn = By.xpath("//button[normalize-space()='Place Order']");
	By placeOdrTitle=By.xpath("//h5[@id='orderModalLabel']");
	By name = By.cssSelector("input#name");
	By country = By.cssSelector("input#country");
	By city = By.cssSelector("input#city");
	By creditCard = By.cssSelector("input#card");
	By month = By.cssSelector("input#month");
	By year = By.cssSelector("input#year");
	By purchseBtn = By.cssSelector("button[onclick='purchaseOrder()']");
	By closeBtn = By.xpath(
			"//div[@id='orderModal']//div[@role='document']//div//div//button[@type='button'][normalize-space()='Close']");
	By thankYouMsg =By.xpath("//h2[normalize-space()='Thank you for your purchase!']");
	
	By msgDeytails = By.xpath("//body/div/p[1]");
	By okBtn =By.xpath("//button[normalize-space()='OK']");
	public void clickPlaceOrdrBtn() {
		driver.findElement(placeOrdrBtn).click();
	}
	public WebElement getPlceOdrTitle() {
		return driver.findElement(placeOdrTitle);
	}
	public WebElement setName() {
		return driver.findElement(name);
	}
	public WebElement setCountry() {
		return driver.findElement(country);
	}
	public WebElement setCity() {
		return driver.findElement(city);
	}
	public WebElement setCard() {
		return driver.findElement(creditCard);
	}
	public WebElement setMonth() {
		return driver.findElement(month);
	}
	public WebElement setYear() {
		return driver.findElement(year);
	}
	public WebElement clickPurchaseBtn() {
		return driver.findElement(purchseBtn);
	}
	public WebElement getSucessMsg() {
		return driver.findElement(thankYouMsg);
	}
	public WebElement getMsgDetails() {
		return driver.findElement(msgDeytails);
	}
	public WebElement clickOkBtn() {
		return driver.findElement(okBtn);
	}
}

