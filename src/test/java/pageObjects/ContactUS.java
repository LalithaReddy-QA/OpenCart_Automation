package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUS 
{
	WebDriver driver;
	public ContactUS(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
@FindBy(xpath="//input[@id='input-name']")
WebElement txtname_contact;

@FindBy(xpath="//input[@id='input-email']")
WebElement txtemail_contact;

@FindBy(xpath="//textarea[@id='input-enquiry']")
WebElement txtenquiry_Contact;

@FindBy(xpath="//input[@value='Submit']")
WebElement btnsubmit_Contact;
	    

public void setname(String name)
{
	txtname_contact.sendKeys(name);
}

public void setemail(String email)
{
	txtemail_contact.sendKeys(email);
}
     
public void enquirymssg(String text)
{
	txtenquiry_Contact.sendKeys(text);
}
public void submitbutton()
{
	btnsubmit_Contact.click();
}
	     
}


