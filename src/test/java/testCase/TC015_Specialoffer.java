package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.SpecialOfferPage;
import testBase.BaseClass;

public class TC015_Specialoffer extends BaseClass {
	
	@Test
	public void specialOffer()
	{
		try
		{
			logger.info("****Started TC015_Specialoffer****");
			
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
		    
		    SpecialOfferPage sp=new SpecialOfferPage(driver);
		    sp.enterSearchText("iPhone");
		    sp.clickSearchButton();
		    sp.clickAddToCartButton();
		    logger.info("Special offer added to cart successfully");
		}
		
		catch(Exception e)
		{
			logger.error("Error occurred in specialOffer test case");
			logger.error(e.getMessage());
		}
	}

}
