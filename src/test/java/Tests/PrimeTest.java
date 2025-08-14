package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Primepage;

public class PrimeTest extends Baselibrary {
	
	Primepage obj;
	@BeforeTest
	public void launchurl() {
		launchUrl();
		obj = new Primepage();
	}
	
	@Test(priority=1)
	public void movetoPrime() {
		obj.movetoprime();
	}
	
	@Test(priority=2)
	public void clickonjoinprime() {
		obj.clickonjoinprime();
	}

}
