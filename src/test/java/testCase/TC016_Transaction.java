package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.TransactionPage;
import testBase.BaseClass;

public class TC016_Transaction extends BaseClass {
	
	@Test
	public void transaction()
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
		
	    hp.clickMyAcc();
		hp.clickTransactions();
		logger.info("Clicked on Transactions link");
		
		Thread.sleep(3000);
		
		TransactionPage tp = new TransactionPage(driver);
		tp.clickContinue();
		logger.info("Clicked on Continue button");
		
		}
		catch(Exception e)
		{
			logger.error("Error occured");
		}
	}

}
