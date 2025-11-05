package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ShopLandingloactorPage {

	public WebDriver driver;

	public ShopLandingloactorPage(WebDriver driver) {
		this.driver = driver;
	}

	By homeLink = By.partialLinkText("Home");
	By contactLink = By.partialLinkText("Contact");
	By aboutUsLink = By.linkText("About us");
	By cartLink = By.linkText("Cart");
	By loginLink = By.linkText("Log in");
	By signupLink = By.linkText("Sign up");
	By contactTitle = By.cssSelector("h5#exampleModalLabel");
	By aboutUsTitle = By.cssSelector("h5#videoModalLabel");
	By loginTitle = By.cssSelector("h5#logInModalLabel");
	By sigupTitle = By.cssSelector("h5#signInModalLabel");
	By productStorelabel = By.cssSelector("a#nava");
	By email = By.cssSelector("input#recipient-email");
	By name = By.cssSelector("input#recipient-name");
	By message = By.cssSelector("textarea#message-text");
	By sendMsgBtn = By.cssSelector("button[onclick='send()']");
	By loginCloseBtn = By.cssSelector("div[id='logInModal'] div:nth-child(3) button:nth-child(1)");
	By aboutusClseBtn = By
			.xpath("//div[@id='videoModal']//div//div//div//button[@type='button'][normalize-space()='Close']");
	By sigupCloseBtn = By.xpath(
			"//div[@id='signInModal']//div[@role='document']//div//div//button[@type='button'][normalize-space()='Close']");
	By singUpBtn = By.cssSelector("button[onclick='register()']");
	By usrName = By.xpath("//input[@id='sign-username']");
	By paswd = By.cssSelector("input#sign-password");
	By loginUsrName = By.xpath("//input[@id='loginusername']");
	By loginPswd = By.xpath("//input[@id='loginpassword']");
	By loginBtn = By.cssSelector("button[onclick='logIn()']");
	By welcomeUsername = By.cssSelector("#nameofuser");
	By logout = By.cssSelector("#logout2");
	By nextLink = By.xpath("//button[@id='next2']");

	public WebElement getNextink() {
		return driver.findElement(nextLink);
	}
	public WebElement getHomeLink() {
		return driver.findElement(homeLink);
	}

	public WebElement getContactLink() {
		return driver.findElement(contactLink);
	}

	public WebElement getAboutUsLink() {
		return driver.findElement(aboutUsLink);
	}

	public WebElement getCartLink() {
		return driver.findElement(cartLink);
	}

	public WebElement getLoginLink() {
		return driver.findElement(loginLink);
	}

	public WebElement getSignupLink() {
		return driver.findElement(signupLink);
	}

	public WebElement getContactTitle() {
		return driver.findElement(contactTitle);
	}

	public WebElement getAboutUsTitle() {
		return driver.findElement(aboutUsTitle);
	}

	public WebElement getLoginTitle() {
		return driver.findElement(loginTitle);
	}

	public WebElement getSigupTitle() {
		return driver.findElement(sigupTitle);
	}

	public String getProductStorelabel() {
		return driver.findElement(productStorelabel).getText();
	}

	public void setEmail(String Email) {
		driver.findElement(email).sendKeys(Email);
	}

	public void setName(String Name) {
		driver.findElement(name).sendKeys(Name);
	}

	public void setMessage(String Message) {
		driver.findElement(message).sendKeys(Message);
	}

	public void clickSendMsgBtn() {
		driver.findElement(sendMsgBtn).click();
	}

	public void clickCloseBtn() {
		driver.findElement(aboutusClseBtn).click();
	}

	public void clickLoginCloseBtn() {
		driver.findElement(loginCloseBtn).click();
	}

	public void clickSingupCloseBtn() {
		driver.findElement(sigupCloseBtn).click();
	}

	public void clickSigUpBtn() {
		driver.findElement(singUpBtn).click();
	}

	public void clickLoginBtn() {
		driver.findElement(loginBtn).click();
	}

	public void clickLogoutBtn() {
		driver.findElement(logout).click();
	}

	public void setUserName(String name) {
		driver.findElement(usrName).sendKeys(name);
	}

	public void setPwd(String pswd) {
		driver.findElement(paswd).sendKeys(pswd);
	}

	public void setloginUserName(String name) {
		driver.findElement(loginUsrName).sendKeys(name);
	}

	public void setloginPwd(String pswd) {
		driver.findElement(loginPswd).sendKeys(pswd);
	}

	public String getAfterLoginUsername() {
		return driver.findElement(welcomeUsername).getText();
	}
}