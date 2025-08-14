package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Next_slidepage;

public class Next_slideTest extends Baselibrary {
	
	Next_slidepage obj;
	@BeforeTest
	public void launchurl() {
		launchUrl();
		obj = new Next_slidepage();
	}
	
	@Test(priority=1)
	public void clickonslide() {
		obj.clickonslide();
	}

}
