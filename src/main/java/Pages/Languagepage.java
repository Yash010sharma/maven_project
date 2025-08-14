package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baselibrary.Baselibrary;

public class Languagepage extends Baselibrary {
	public Languagepage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[@class=\"nav-line-2\"]")
	private WebElement language;
	
	@FindBy(xpath="//i[@class=\"icp-radio\"]")
	private WebElement clicklanguage;
	
	
	public void movetolanguage() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(language));
		Actions act = new Actions(driver);
		act.moveToElement(language).build().perform(); 
	}
	
	public void clickonhindi() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(clicklanguage));
		clicklanguage.click();
	}

}
