package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartLocatorPage {
	public WebDriver driver;

	public CartLocatorPage(WebDriver driver) {
		this.driver = driver;
	}

	By itemname = By.xpath("//tbody[@id='tbodyid']//tr//td[2]");
	By itemPrice = By.xpath("//tbody[@id='tbodyid']//tr//td[3]");
	By itemDelete = By.xpath("(//a[@href='#'][normalize-space()='Delete'])");
	By placeOrderBtn = By.cssSelector("button[type='button'][data-toggle='modal']");
	By productslabel = By.xpath("//h2[normalize-space()='Products']");
	By totalCount = By.xpath("//div[@class='panel-heading']//h3[@id='totalp']");

	public WebElement clickPlaceOrdBtn() {

		return driver.findElement(placeOrderBtn);
	}

	public String getProductslabel() {
		return driver.findElement(productslabel).getText();
	}

	public List<WebElement> getItemNames() {
		return driver.findElements(itemname);
	}

	public List<WebElement> getItemPrice() {
		return driver.findElements(itemPrice);
	}

	public List<WebElement> deleteItem() {
		return driver.findElements(itemDelete);
	}
	
	public WebElement getTotalCount() {
		return driver.findElement(totalCount);
	}
}
