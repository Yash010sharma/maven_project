package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Allpage;

public class AllTest extends Baselibrary {
	
	Allpage obj;
	@BeforeTest
	public void launchurl() {
		launchUrl();
		obj= new Allpage();
	}
	
	@Test(priority=1)
	public void clickonAll() {
		obj.clickonAll();
	}
    
	@Test(priority=2)
	public void selectbyindex() {
		obj.dropdownselectbytext();
	}  
	
	@Test(priority=3)
	public void clickonsearch() {
		obj.clickonsearch();
	}

}
