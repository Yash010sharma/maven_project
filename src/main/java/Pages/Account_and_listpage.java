package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baselibrary.Baselibrary;

public class Account_and_listpage extends Baselibrary{
	public Account_and_listpage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()=\"Hello, sign in\"]")
	private WebElement accountandlist;
	
	@FindBy(xpath="//span[text()=\"Wish from Any Website\"]")
	private WebElement wish_from;
	
	public void movetoaccountandlist() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(accountandlist));
		Actions act = new Actions(driver);
		act.moveToElement(accountandlist).build().perform();
	}
	
	public void clickonwish_from() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(wish_from));
		wish_from.click();
	}

}
