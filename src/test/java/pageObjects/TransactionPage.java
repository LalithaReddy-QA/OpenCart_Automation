package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class TransactionPage extends BasePage {
	
	public TransactionPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(xpath= "//a[normalize-space()='Continue']")
	WebElement continuebtn;
	
	public void clickContinue()
	{
		continuebtn.click();
	}

	
}
