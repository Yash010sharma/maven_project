package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baselibrary.Baselibrary;

public class Loginpage extends Baselibrary{
    
	public Loginpage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class=\"nav-cart-icon nav-sprite\"]")
	private WebElement cart;
	
	@FindBy(xpath="//a[@id=\"a-autoid-0-announce\"]")
	private WebElement signin;
	
	@FindBy(xpath="//input[@id=\"ap_email_login\"]")
	private WebElement Enter;
	
	@FindBy(xpath="//input[@aria-labelledby=\"continue-announce\"]")
	private WebElement Continue;
	
	@FindBy(xpath="//input[@id=\"ap_password\"]")
	private WebElement password;
	
	@FindBy(xpath="//input[@id=\"signInSubmit\"]")
	private WebElement Submit;
	
	public void clickoncart() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(cart));
		cart.click();
	}
	
   public void clickonsignin() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(signin));
	   signin.click();
   }
   
   public void sendkeys() {
	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.visibilityOf(Enter));
	   Enter.sendKeys(getreaddata(0,1,1));
   }
   
   public void clickoncontinue() {
	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.elementToBeClickable(Continue));
	   Continue.click();
   }
   
   public void sendpassword() {
	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.visibilityOf(password));
	   password.sendKeys("Yashs12*-@");
   }
   
   public void clickonSubmit() {
	   WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.elementToBeClickable(Submit));
	   Submit.click();
   }
	
}
