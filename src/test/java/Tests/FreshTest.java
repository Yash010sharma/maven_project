package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Freshpage;

public class FreshTest extends Baselibrary{
	
	Freshpage obj;
	@BeforeTest
	public void launchurl() {
		launchUrl();
		obj = new Freshpage();
	}
	
	@Test(priority=1)
	public void moveonfresh() {
		obj.moveonfresh();
	}
	
	@Test(priority=2)
	public void clickonfreshdropdown() {
		obj.clickonfreshdropdown();
	}

}
