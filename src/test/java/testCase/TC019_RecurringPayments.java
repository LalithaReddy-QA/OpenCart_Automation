package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.RecurringPaymentPage;
import testBase.BaseClass;

public class TC019_RecurringPayments extends BaseClass {
	
	@Test()
	public void verify_payments() {
		HomePage hp = new HomePage(driver);
	    hp.clickMyAcc();
	    logger.info("Clicked on My Account");

	    hp.clickLogin();
	    logger.info("Clicked on Login");

	    LoginPage lp = new LoginPage(driver);
	    logger.info("Login page opened");

	    lp.setEmail(p.getProperty("email"));
	    lp.setpassword(p.getProperty("password"));
	    lp.clickloginbtn();

	    logger.info("Login Successful");

	    DashboardPage dp = new DashboardPage(driver);
	    logger.info("Dashboard opened");

	    boolean targetpage = dp.ismyaccountDisplayed();

	    Assert.assertTrue(targetpage,
	            "My Account heading is not displayed");
	    
	    logger.info("Login Successful and My Account is displayed");
	    
	    hp.clickRecurringPayment();
	    logger.info("Clicked on Recurring Payments");
	    logger.info("Recurring Payments page opened");
		
	    RecurringPaymentPage rp = new RecurringPaymentPage(driver);
	    rp.Continuebtn();
	}

}
