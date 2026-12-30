package testCase;

import org.testng.annotations.Test;

import pageObjects.GiftCertificatePage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC017_GiftCertificate extends BaseClass
{
	@Test
	public void giftcertificate()
	{
		logger.info("****Started TC017_GiftCertificate****");
		HomePage hp = new HomePage(driver);
		hp.clickGiftCertificates();	
		logger.info("Navigated to Contact Us page");
		GiftCertificatePage giftcertificatepage = new GiftCertificatePage(driver);
		logger.info("Filling out the gift certificate form");
		giftcertificatepage.recname("John Doe");
		giftcertificatepage.email("johndoe@gmail.com");
		giftcertificatepage.yourname("Jane Smith");
		giftcertificatepage.youremail("janesmith@gmail.com");
		giftcertificatepage.radiobutton();
		giftcertificatepage.message("This is a test gift certificate message.");
		giftcertificatepage.ramount("50");
		giftcertificatepage.chkagree();
		logger.info("Submitting the gift certificate form");
		giftcertificatepage.continuebutton();
		logger.info("****Completed TC017_GiftCertificate****");
	}

}
