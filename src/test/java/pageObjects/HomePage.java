package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[normalize-space()='My Account']")
    WebElement lnkMyAcc;

    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement lnkRegister;
    
    @FindBy(xpath = "//a[normalize-space()='Login']")
    WebElement lnkLogin;
    
    @FindBy(xpath = "//a[normalize-space()='Contact Us']")
    WebElement lnkContactUs;
    
    @FindBy(xpath = "//a[normalize-space()='Specials']")
    WebElement lnkSpecialOffers;
    
    @FindBy(xpath = "//a[normalize-space()='Transactions']")
    WebElement lnkTransactions;
    
    @FindBy(xpath = "//a[normalize-space()='Gift Certificates']")	
    WebElement lnkGiftCertificates;
    
    @FindBy(xpath = "//a[@class='list-group-item'][normalize-space()='Recurring payments']")
    WebElement lnkRecurringPayment;
    
    @FindBy(xpath = "//a[normalize-space()='Reward Points']")
    WebElement lnkRewardPoints;
    
    @FindBy(xpath = "(//a[@class='list-group-item'][normalize-space()='Downloads'])[1]")
    WebElement lnkDownloads;

    public void clickMyAcc() {
        lnkMyAcc.click();
    }

    public void clickRegister() {
        lnkRegister.click();
    }
    
    public void clickLogin() {
    	lnkLogin.click();
    }
    
    public void clickContactUs() {
		lnkContactUs.click();
	}
    
    public void clickSpecialOffers() {
		lnkSpecialOffers.click();
	}
    
    public void clickTransactions() {
		lnkTransactions.click();
	}
    
    public void clickGiftCertificates() {
		lnkGiftCertificates.click();
	}
    
    public void clickRecurringPayment() {
    	lnkRecurringPayment.click();
    }
    
    public void clickRewardPoints() {
		lnkRewardPoints.click();
	}
    
    public void clickDownloads() {
    	lnkDownloads.click();
    }
}

