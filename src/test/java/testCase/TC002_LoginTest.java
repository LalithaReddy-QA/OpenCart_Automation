package testCase;

import testBase.BaseClass;
import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TC002_LoginTest extends BaseClass {

	@Test(groups ={"sanity", "Master"})
	public void verify_login()
	{
		try
		{
			logger.info("****Started TC002_LoginTest****");
			
			HomePage hp=new HomePage(driver);
			hp.clickMyAcc();
<<<<<<< HEAD
			hp.clickLogin();
			
			LoginPage lp=new LoginPage(driver);
			
=======
			logger.info("clicked on My Account");
			hp.clickLogin();
			logger.info("clicked on login");
			
			LoginPage lp=new LoginPage(driver);
			logger.info("login page opened");
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
			lp.setEmail(p.getProperty("email"));
			lp.setpassword(p.getProperty("password"));
			lp.clickloginbtn();
			logger.info("Login Sucessfull");
			
			DashboardPage dp=new DashboardPage(driver);
<<<<<<< HEAD
	        boolean targetpage = dp.ismyaccountDisplayed();
	        Assert.assertTrue(targetpage, "My Account heading is not displayed");
	
	        logger.info("Login Successful and My Account is displayed");
=======
			logger.info("Dashboard opened");
	        boolean targetpage = dp.ismyaccountDisplayed();
	        Assert.assertTrue(targetpage, "My Account heading is not displayed");
		    logger.info("Login Successful and My Account is displayed");
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
		}
	    catch(Exception e)
	    {
	        logger.error("Test failed: " + e.getMessage());
	        Assert.fail("Test failed due to exception: " + e.getMessage());
	    }

			logger.info("****Finished TC002_LoginTest****");
	}

}
