package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration()
	{
		try
		{
		logger.info("*****Starting TC001_AccountRegistrationTest*****");
		
		HomePage hp=new HomePage(driver);
		hp.clickMyAcc();
		logger.info("clicked on My Account");

		hp.clickRegister();
		logger.info("clicked on Registration");

		
		AccountRegistrationPage accreg=new AccountRegistrationPage(driver);
<<<<<<< HEAD
		
		logger.info("Providing Details to Register");

=======
		logger.info("Registration page opened..");
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
		accreg.setFirstname(randomeString());
		accreg.setlname(randomeString());
		accreg.setEmail(randomeString()+ "@gmail.com");
		accreg.setTelephoneNo(randomeNumber());
		String Password=randomeAlphaNumeric();
		accreg.setpassword(Password);
		accreg.setconfpassword(Password);
		accreg.checkpolicy();
		accreg.clickcontinuebtn();
<<<<<<< HEAD
		String conf=accreg.msgConfirmation();
		
		if (conf.equals("Your Account Has Been Created!"))
		{
=======
		logger.info("Provided Details to Register..");
		String conf=accreg.msgConfirmation();
		if (conf.equals("Your Account Has Been Created!"))
		{
			logger.info("Account created..");
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
			Assert.assertTrue(true);
		}
		else
		{
<<<<<<< HEAD
			logger.error("Test Failed.....");
=======
			logger.error("Account creation failed");
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
			Assert.assertTrue(false);
		}
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}
<<<<<<< HEAD
		logger.info("Registration Success");
=======
		logger.info("****Finished TC001_AccountRegistrationTest****");
>>>>>>> b8f4eab4b387857d8b730cbfce05dd2293a728d3
	}
	
}
