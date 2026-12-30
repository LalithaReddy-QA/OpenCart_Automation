package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;

public class RewardPointsPage extends BaseClass {
	
	public RewardPointsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//a[normalize-space()='Continue']")
	WebElement btncontinue;
	
	public void reward_point() 
	{
		btncontinue.click();
	}

}
