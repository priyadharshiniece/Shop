package pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CategoriesLocatorPage {

	public WebDriver driver;

	public CategoriesLocatorPage(WebDriver driver) {
		this.driver = driver;
	}

	By categories = By.cssSelector("#cat");
	By phones = By.xpath("//a[@id='itemc'][1]");
	By laptops = By.xpath("//a[@id='itemc'][2]");
	By monitors = By.xpath("//a[@id='itemc'][3]");
	By itemCost = By.xpath("//div[@class='card-block']//h5");
	By itemDescription = By.xpath("//div[@class='card-block']//p");
	By itemName = By.xpath("//h4[@class='card-title']");
	By itemImg = By.xpath("//div[@class='card h-100']//img");

	public WebElement getCategories() {
		return driver.findElement(categories);
	}

	public void clickPhones() {
		driver.findElement(phones).click();
	}

	public void clickLaptops() {
		driver.findElement(laptops).click();
	}

	public void clickMonitors() {
		driver.findElement(monitors).click();
	}

	public List<WebElement> getItemname() {
		return driver.findElements(itemName);
	}
	public List<WebElement> getItemImg() {
		return driver.findElements(itemImg);
	}

	public List<WebElement> getItemCost() {
		return driver.findElements(itemCost);
	}

	public List<WebElement> getItemDesc() {
		return driver.findElements(itemDescription);
	}
}
