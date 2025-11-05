package utils;

import java.io.IOException;



import pageObjects.PageObjectManager;
import stepDefinations.Categories;

public class TextContext {
	
	//public WebDriver driver;
	public TestBase testbase;
	public PageObjectManager pageObjectManager;
	public ReusableMethods reusableMethods;
	public Categories categories;
	public TextContext() throws IOException {		
	
		testbase = new TestBase();
		pageObjectManager=new PageObjectManager(testbase.initialization());
		reusableMethods = new ReusableMethods(testbase.initialization());
		 //categories=new Categories((TextContext) testbase.driver) ;
	}

}
