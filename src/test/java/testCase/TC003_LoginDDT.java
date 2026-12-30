
package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.DashboardPage;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class, groups = "DataDriven")
    public void Verify_loginDDT(String Email, String pwd, String exprslt) {

        try {
            logger.info("*****Starting TC003_LoginDDT*****");

            HomePage hp = new HomePage(driver);
            hp.clickMyAcc();
            logger.info("Clicked on My Account");

            hp.clickLogin();
            logger.info("Clicked on Login button");

            LoginPage lp = new LoginPage(driver);
            logger.info("Login page opened");

            lp.setEmail(Email);
            lp.setpassword(pwd);
            lp.clickloginbtn();
            logger.info("Login submitted");

            DashboardPage dp = new DashboardPage(driver);
            logger.info("Dashboard page opened");

            boolean targetpage = dp.ismyaccountDisplayed();

            if (exprslt.equalsIgnoreCase("Valid")) {

                if (targetpage) {
                    dp.logoutbtn();
                    Assert.assertTrue(true);
                } else {
                    Assert.fail("Valid login failed");
                }
            }

            if (exprslt.equalsIgnoreCase("Invalid")) {

                if (targetpage) {
                    dp.logoutbtn();
                    Assert.fail("Invalid login unexpectedly succeeded");
                } else {
                    Assert.assertTrue(true);
                }
            }

        } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }

        logger.info("*****Finished TC003_LoginDDT*****");
    }
}
