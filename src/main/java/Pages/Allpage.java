package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baselibrary.Baselibrary;

public class Allpage extends Baselibrary{
	public Allpage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class=\"nav-search-scope nav-sprite\"]")
	private WebElement All;
	
	@FindBy(xpath="//select[@aria-describedby=\"searchDropdownDescription\"]")
	private WebElement dropdown;
	
	@FindBy(xpath="//input[@id=\"nav-search-submit-button\"]")
	private WebElement search;
	
	public void clickonAll() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(All));
		All.click();
	}
	
	public void dropdownselectbytext() {
		Select sec = new Select(dropdown);
		sec.selectByVisibleText("Amazon Fashion");
	}
	
	public void clickonsearch() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(search));
		search.click();
	}
	

}
 