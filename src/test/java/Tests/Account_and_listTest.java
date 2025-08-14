package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Account_and_listpage;

public class Account_and_listTest extends Baselibrary  {
	
	Account_and_listpage obj;
	@BeforeTest
	public void launchurl() {
		launchUrl();
		obj = new Account_and_listpage();
	}
	
	@Test(priority=1)
	public void movetoaccount() {
		obj.movetoaccountandlist();
	}
	
	@Test(priority=2)
	public void clickonwish_from() {
		obj.clickonwish_from();
	}

}
