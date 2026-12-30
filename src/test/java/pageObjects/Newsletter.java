package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import testBase.BaseClass;

public class Newsletter extends BaseClass {
	public Newsletter(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//ul[@class='list-unstyled']//a[normalize-space()='Newsletter']")
	WebElement newsletter;
	
	@FindBy(xpath="//label[normalize-space()='Yes']")
	WebElement radiobutton;//yes button
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement contin;
	
	public void News_Letter()
	{
		newsletter.click();
	}
	
	public void radio_button()
	{
		radiobutton.click();
	}
	
	public void continbutton()
	{
		contin.click();
	}

}
