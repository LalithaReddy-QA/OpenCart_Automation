package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.Newsletter;
import testBase.BaseClass;

public class TC013_Newsletter extends BaseClass {
	@Test()
	public void verify_Newsletter()
	{
	try
	{
	logger.info("****Started TC007 Wishlist****");
	
	HomePage hp=new HomePage(driver);
	hp.clickMyAcc();
	hp.clickLogin();
	
	LoginPage lp=new LoginPage(driver);	
	logger.info("Login Page displayed");

	lp.setEmail(p.getProperty("email"));
	lp.setpassword(p.getProperty("password"));
	lp.clickloginbtn();
	logger.info("Login Sucessfull");
	
	DashboardPage dp=new DashboardPage(driver);
    boolean targetpage = dp.ismyaccountDisplayed();
    Assert.assertTrue(targetpage, "My Account heading is not displayed");
    logger.info("Login Successful and My Account is displayed");
    
    Newsletter np=new Newsletter(driver);
    np.News_Letter();
    np.radio_button();
    np.continbutton();
	logger.info("Newsletter subscription done successfully");
	}
	catch(Exception e)
	{
		logger.error("Error occured");
	}

	}
	
}
