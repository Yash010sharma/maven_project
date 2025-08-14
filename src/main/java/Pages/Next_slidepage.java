package Pages;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Baselibrary.Baselibrary;

public class Next_slidepage extends Baselibrary{
	public Next_slidepage() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//i[@class=\"a-icon a-icon-next-rounded\"]")
	private WebElement next_slide;
	
	public void clickonslide() {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(next_slide));
		for(int i =0; i<=3;i++) {
			next_slide.click();
		}
	}
}
