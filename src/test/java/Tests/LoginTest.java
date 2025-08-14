package Tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import Baselibrary.Baselibrary;
import Pages.Loginpage;

public class LoginTest extends Baselibrary {
	
	 Loginpage obj=null;
	 @BeforeTest
	public void launchurl() {
		launchUrl();
		obj = new Loginpage();
	}
	 
	 @Test(priority=1)
	 public void clickoncart() {
		 obj.clickoncart();
	 }
	 
	 @Test(priority=2)
	 public void clickonsignin() {
		 obj.clickonsignin();
	 }
	 
	 @Test(priority=3)
	 public void sendkeys() {
		 obj.sendkeys();
	 }
	 
	 @Test(priority=4)
	 public void clickoncontinue() {
		 obj.clickoncontinue();
	 }
	 
	 @Test(priority=5)
	 public void sendpassword() {
		 obj.sendpassword();
	 }
	 
	 @Test(priority=6)  
	 public void clickonSubmit() {
		 obj.clickonSubmit();
	 }

}
