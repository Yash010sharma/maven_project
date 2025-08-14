package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Languagepage;

public class LanguageTest extends Baselibrary {
	
	Languagepage obj;
	@BeforeTest
	public void launchurl() {
		launchUrl();
		obj= new Languagepage();
	}
	
	@Test(priority=1)
	public void movetolanguage() {
		obj.movetolanguage();
	}
	
	@Test(priority=2)
	public void clickonHindi() {
		obj.clickonhindi();
	}

}
