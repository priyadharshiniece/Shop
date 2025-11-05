package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductDescriptionLocatorPage {
	
	public WebDriver driver;
	
	public ProductDescriptionLocatorPage(WebDriver driver) {
	this.driver=driver;
	}
	By itemPrice = By.xpath("//h3[@class='price-container']");
	By addToCart = By.cssSelector("a.btn.btn-success.btn-lg");
	By itemName = By.xpath("//h2[@class='name']");
	By itemDesc = By.cssSelector("div#more-information");
	By Totalprice = By.cssSelector("h3#totalp");
	By placeOrderBtn = By.cssSelector("button[type='button'][data-toggle='modal']");
	By recieptDetails = By.cssSelector("p[class='lead text-muted ']");
	By thankyouMsg = By.xpath("//h2[normalize-space()='Thank you for your purchase!']");
	By okBtn = By.xpath("//button[normalize-space()='OK']");
	
	
	public WebElement getItemNames() {
		return driver.findElement(itemName);
	}
	public WebElement getItemPrice() {
		return driver.findElement(itemPrice);
	}
	public WebElement getItemDesc() {
		return driver.findElement(itemDesc);
	}
	public WebElement getAddtoCartBtn() {
		return driver.findElement(addToCart);
	}
	public WebElement getTotalPrice() {
		return driver.findElement(Totalprice);
	}
}
