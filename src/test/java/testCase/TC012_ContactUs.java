package testCase;

import org.testng.annotations.Test;

import pageObjects.ContactUS;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC012_ContactUs extends BaseClass {
	
	@Test
	public void contactUs() throws InterruptedException {
		logger.info("****Started TC012_ContactUs****");
		HomePage hp = new HomePage(driver);
		hp.clickContactUs();	
		logger.info("Navigated to Contact Us page");
		ContactUS contactUsPage = new ContactUS(driver);
		logger.info("Filling out the contact form");
		contactUsPage.setname("John Doe");
		contactUsPage.setemail("johndoe@gmail.com");
		contactUsPage.enquirymssg("This is a test enquiry message.");
		logger.info("Submitting the contact form");
		contactUsPage.submitbutton();
		
	}
}
