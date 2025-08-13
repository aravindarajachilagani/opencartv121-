package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import pageObjects.loginPage;
import testBase.BaseClass;

public class TC002_loginTest extends BaseClass{
	
	@Test(groups={"sanity","Master"})
	
	public void verify_login()
	{
		logger.info("**********Startign TC002_loginTest********** ");
		try
		{
		//HomePage
			
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//login
		loginPage lp=new loginPage(driver);
		lp.setemail(p.getProperty("email"));		//targetPage,true,"login failed
		lp.setpassword(p.getProperty("password"));
		lp.clickLogin();
		
		//MyAccount
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetPage=macc.isMyAccountPageExists();
		
		
		logger.info("**********Finished TC002_loginTest********** ");
		


		Assert.assertEquals(targetPage, true,"login failed");
			//OR
		//Assert.assertTrue(targetPage);
		}
			catch(Exception e)
		{
		Assert.fail();
		}
		
		}
}