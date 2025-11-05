package pageObjects;

import org.openqa.selenium.WebDriver;

import stepDefinations.Categories;
import utils.TextContext;

public class PageObjectManager {

public WebDriver driver;
public ShopLandingloactorPage shopLandingloactorPage;
public PlaceOrderLocatorPage placeOrderLocatorPage;
public ProductDescriptionLocatorPage productDescriptionLocatorPage;
public CartLocatorPage cartLocatorPage;
public CategoriesLocatorPage categoriesLocatorPage;

public PageObjectManager(WebDriver driver){
	this.driver=driver;
}
public ShopLandingloactorPage getShopLandingloactorObject() {
	
	shopLandingloactorPage = new ShopLandingloactorPage(driver);
	return shopLandingloactorPage ;
	
}

public PlaceOrderLocatorPage getPlaceOrderLocatorObeject() {
	 placeOrderLocatorPage=new PlaceOrderLocatorPage(driver);
	 return placeOrderLocatorPage;
}

public ProductDescriptionLocatorPage getProductDescLocatorObject() {
	productDescriptionLocatorPage = new ProductDescriptionLocatorPage(driver);
	return productDescriptionLocatorPage;
} 

public CategoriesLocatorPage getCatogoriesLocatorObject() {
	categoriesLocatorPage= new CategoriesLocatorPage(driver);
	return categoriesLocatorPage;
}

public CartLocatorPage getCartLocatorPage() {
	cartLocatorPage= new CartLocatorPage(driver);
	return cartLocatorPage;
}


}
