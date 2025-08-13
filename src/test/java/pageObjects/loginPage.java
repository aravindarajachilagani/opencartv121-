package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

public class loginPage extends BasePage{
	
	WebDriver driver;
	public loginPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//input[@id='input-email']")
	WebElement txtemailAddress;

@FindBy(xpath="//input[@id='input-password']")  
WebElement txtpassword;

@FindBy(xpath="//input[@value='Login']") 
WebElement Login;
//@FindBy(xpath="//input[@value='Login']") @CacheLookup private WebElement login;


	public void setemail(String email) {
		txtemailAddress.sendKeys(email);
	}
	
	public void setpassword(String pwd) {
		txtpassword.sendKeys(pwd);
	}
	
	public void clickLogin() {
		Login.click();
	}
	
	//
	//WebElement loginButton=Wait.until(ExpectedConditions.elementToBeClickable(By.id("loginBtn")));
	
}
