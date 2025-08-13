package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
		WebDriver driver;
	public  AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	


@FindBy(xpath="//input[@id='input-firstname']") 
WebElement txtfirstname;

@FindBy(xpath="//input[@id='input-lastname']")
 WebElement txtlastname;
 
@FindBy(xpath="//input[@id='input-email']")
 WebElement txtEmail;
 
@FindBy(xpath="//input[@id='input-telephone']") 
WebElement txtTelephone;


@FindBy(xpath="//input[@id='input-password']")
WebElement txtpassword;

@FindBy(xpath="//input[@id='input-confirm']")  
WebElement txtConfirmpassword;

@FindBy(xpath="//input[@name='agree']") 
WebElement chkPolicy;

@FindBy(xpath="//input[@value='Continue']")
WebElement btncontinue;	

@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
WebElement msgConfirmation;
	
	public void setfirstname(String fname) {
		txtfirstname.sendKeys(fname);
	}
	
	public void setlastname(String lname) {
		txtlastname.sendKeys(lname);
	}
	

	public void setEmail(String Email) {
		txtEmail.sendKeys(Email);
	}
	
	
	public void setTelephone(String Tel) {
		txtTelephone.sendKeys(Tel);
	}
	
	
	public void setpassword(String pwd) {
		txtpassword.sendKeys(pwd);
	}
	
	public void setConfirmpassword(String pwd) {
		txtConfirmpassword.sendKeys(pwd);
	}
	
	public void setPrivacyPolicy() {
		chkPolicy.click();
	}
	
	public void clickContinue() {
		btncontinue.click();
	}
	
	public String getConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
	}
	
	
	
	/*@FindBy(xpath="//input[@id='gender-male']")
	WebElement chckmale;												//click?
	
	@FindBy(xpath="//input[@id='FirstName']") 
	WebElement txtfirstname;
	
	@FindBy(xpath="//input[@id='LastName']")
	WebElement txtlastname;
	
	@FindBy(xpath="//input[@id='Email']") 
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='Company']") 
	WebElement txtcompanyname;
	

	@FindBy(xpath="//input[@id='Password']")  
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='ConfirmPassword']") 
	WebElement txtconfirmPassword;
	
	@FindBy(xpath="//button[@id='register-button']") 
	WebElement btnregister;
	
	public void checkbox () {
		chckmale.click();
	}
	
	public void setfirstname(String fname) {
		txtfirstname.sendKeys(fname);
	}
	
	public void setlastname(String lname) {
		txtlastname.sendKeys(lname);
	}
	
	public void setEmail(String email) {
		txtemail.sendKeys(email);
	}
	
	public void setcompanyname(String company) {
		txtcompanyname.sendKeys(company);
	}
	
	
	public void setpassword(String pwd) {
		txtpassword.sendKeys(pwd);
	}
	
	public void setConfirmpassword(String pwd) {
		txtconfirmPassword.sendKeys(pwd);
	}
		
	public void txtregister() {
		btnregister.click();
	}
*/
	
}
