package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{


	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration()
	{
		
		logger.info("******* Starting TC001_AccountRegistrationTest*********");
		
		try
		{
		HomePage hp=new HomePage(driver);
	
		hp.clickMyAccount();
		logger.info("clicked on MyAccount link");
		hp.clickRegister();
		logger.info("clicked on Register link");
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("providing customer details....");
		regpage.setfirstname(randomeStirng().toUpperCase());
		regpage.setlastname(randomeStirng().toUpperCase());
		regpage.setEmail(randomeStirng()+"@gmail.com");   //randomly generated the email 
		regpage.setTelephone(randomeNumber());
		
		String password=randomeAlphaNumberic();
		
		regpage.setpassword(password);
		regpage.setConfirmpassword(password);
		
		regpage.setPrivacyPolicy();
		regpage.clickContinue();
		
		logger.info("validating expected message.....");
		String confmsg=regpage.getConfirmationMsg();	
		Assert.assertEquals(confmsg, "Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("Test failed..");
			//logger.debug("Debug logs..");
			Assert.fail();
		}
		
		logger.info("******* Finished TC001_AccountRegistrationTest*********");
	}

}
