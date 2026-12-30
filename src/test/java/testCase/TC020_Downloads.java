package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.DownloadsPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC020_Downloads extends BaseClass {
	
	@Test()
	public void testDownloads() {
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
		    
		    hp.clickDownloads();
		    logger.info("Clicked on Downloads");
		    logger.info("Downloads page opened");
		    DownloadsPage dp1 = new DownloadsPage(driver);
		    dp1.clickContinue();
		    logger.info("Clicked on Continue");
		}
}
