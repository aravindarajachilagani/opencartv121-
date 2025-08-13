package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import pageObjects.loginPage;
import testBase.BaseClass;
import utilities.DataProviders;

/*Data is vaild - login sucess - test pass - logout
 * data is valid -- login failed --test fail
 * 
 * data is invalid --login success -- testfail --logout
 * data is invaild --login failed-- test pass
 */
public class TC003_loginDDT extends BaseClass {
	 
	@Test(dataProvider="loginData",dataProviderClass=DataProviders.class,groups="datadriven") //getting data provider from different class
	public void verify_loginDDT(String email,String pwd,String exp)
	{
		logger.info("**********Strating TC003_loginDDT*********");
		
			try	
			{
		//HomePage
				Thread.sleep(3000);
				HomePage hp=new HomePage(driver);
				hp.clickMyAccount();
				hp.clickLogin();
				
				//login
				loginPage lp=new loginPage(driver);
				lp.setemail(email);		//targetPage,true,"login failed
				lp.setpassword(pwd);
				lp.clickLogin();
				
				//MyAccount
				MyAccountPage macc=new MyAccountPage(driver);
				boolean targetPage=macc.isMyAccountPageExists();
			
				/*Data is vaild - login sucess - test pass - logout
			 						login failed --test fail
				 * 
				 * data is invalid --login success -- testfail --logout
									login failed-- test pass
				 */
				
	if(exp.equalsIgnoreCase("Valid"))
	{
		if(targetPage==true)
		{										//*Data is vaild - login sucess - test pass - logout
															//login failed --test fail
			macc.clickLogout();
			Assert.assertTrue(true);					//this is fromline 46-59
			
		}
		else
		{
			Assert.assertTrue(false);
		}
	}
		if(exp.equalsIgnoreCase("Invalid"))					// data is invalid --login success -- testfail --logout
		{													//login failed-- test pass
				if(targetPage==true)
				{
					macc.clickLogout();
					Assert.assertTrue(false);	
				}
																				
				else
				{
					Assert.assertTrue(true);
				}

		}
			}catch(Exception e)
			{
				Assert.fail();
			}
						logger.info("**********finished TC003_loginDDT*********");
	}

}
