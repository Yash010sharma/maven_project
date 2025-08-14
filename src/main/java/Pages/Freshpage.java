package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baselibrary.Baselibrary;

public class Freshpage extends Baselibrary{
	public Freshpage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//span[text()=\"Fresh\"]")
	private WebElement Fresh;
	
	@FindBy(xpath="//img[@alt=\"Amazon Fresh\"]")
	private WebElement freshdropdown;

	public void moveonfresh() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Fresh));
		Actions act = new Actions(driver);
		act.moveToElement(Fresh).build().perform();
	}
	
	public void clickonfreshdropdown() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(freshdropdown));
		freshdropdown.click();
	}
}
