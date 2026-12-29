package pageObjects;

<<<<<<< HEAD
=======
import java.time.Duration;

>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
<<<<<<< HEAD
=======
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3

public class DashboardPage extends BasePage{

	public DashboardPage(WebDriver driver) {
		super(driver);
        PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//h2[text()='My Account']")
	WebElement MsgHeading;
	
	@FindBy(xpath= "//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement lnklogout;
<<<<<<< HEAD
=======
	
	@FindBy(xpath= "//a[normalize-space()='Address Book']")
	WebElement lnkaddressbook;
	
	@FindBy(xpath= "//a[normalize-space()='Register for an affiliate account']")
	WebElement lnkaffilicateacc;
	
	@FindBy(xpath= "//div[contains(@class,'alert-success')]")
	WebElement successmsg;
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3

	public boolean ismyaccountDisplayed()
	{
	    try
	    {
	        return MsgHeading.isDisplayed();
	    }
	    catch(Exception e)
	    {
	        System.out.println("My Account element not found: " + e.getMessage());
	        return false;
	    }
	
	}
	
<<<<<<< HEAD
=======
	public void addressbookbtn()
	{
		lnkaddressbook.click();
	}
	
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
	public void logoutbtn()
	{
		lnklogout.click();
	}
<<<<<<< HEAD
=======
	
	public void clickaffiliateacc()
	{
		lnkaffilicateacc.click();
	}
	
	public boolean displayedsuccessmessage()
	{
	    try
	    {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	        wait.until(ExpectedConditions.visibilityOf(successmsg));
	        return true;
	    }
	    catch(Exception e)
	    {
	        return false;
	    }
	}
	
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
}
