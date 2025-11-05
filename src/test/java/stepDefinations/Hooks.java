package stepDefinations;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import pageObjects.CategoriesLocatorPage;
import pageObjects.ProductDescriptionLocatorPage;
import utils.TestContextSetup;
import utils.TextContext;

public class Hooks {

	TextContext textContext;
	CategoriesLocatorPage categoriesLocatorPage;
	ProductDescriptionLocatorPage productDescriptionLocatorPage;
	int listOfItems;
	static String itemname;
	static String itemPrice;
	static String itemDesc;
	public Hooks(TextContext textContext) {
	this.textContext = textContext;
	categoriesLocatorPage = textContext.pageObjectManager.getCatogoriesLocatorObject();
	productDescriptionLocatorPage = textContext.pageObjectManager.getProductDescLocatorObject();
		}
	
@Before("@test")
public void beforemethod() {
	
	listOfItems = categoriesLocatorPage.getItemDesc().size();
	System.out.println(listOfItems);
	for (int i = 0; i < listOfItems; i++) {
		if (categoriesLocatorPage.getItemname().get(i).getText().equalsIgnoreCase("Nokia lumia 1520")) {

			itemname = categoriesLocatorPage.getItemname().get(i).getText();
			itemPrice = categoriesLocatorPage.getItemCost().get(i).getText();
			itemDesc = categoriesLocatorPage.getItemDesc().get(i).getText();
			categoriesLocatorPage.getItemImg().get(i).click();

			break;
		}

	}
	
}
	@After
	public void AfterScenario() throws IOException {
		textContext.testbase.initialization().quit();
	}

	@AfterStep
	public void AddScreenshot(Scenario scenario) throws IOException {
		WebDriver driver = textContext.testbase.initialization();
		if (scenario.isFailed()) {
	
			// screenshot
			File sourcePath = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			byte[] fileContent = FileUtils.readFileToByteArray(sourcePath);
			scenario.attach(fileContent, "image/png", "image");
			
		}
	}
}