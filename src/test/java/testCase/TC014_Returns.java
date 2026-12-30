package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.Returns_Page;
import testBase.BaseClass;

public class TC014_Returns extends BaseClass {
	@Test()
	public void verify_Returns()
	{
	try
	{
	logger.info("****Started TC014_Returns****");
	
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
    
    Returns_Page rp=new Returns_Page(driver);
    rp.itemreturn();
    
	}
	catch(Exception e)
	{
		logger.error("Error occured");
	}

	}
}
