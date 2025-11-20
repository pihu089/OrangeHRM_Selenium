package com.pages;

import com.base.BasePage;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;


public class LoginPage extends BasePage {


	@FindBy(name = "username") 
	private WebElement orangeUsername;
	
	@FindBy(name = "password") 
	private WebElement orangePassword;
	 
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;
	 
	//error case
	 @FindBy(className = "oxd-alert-content-text")

	private WebElement loginError;



	public void enterUsername(String un) {
		type(orangeUsername, un); 
	}
	public void enterPassword(String pwd) { 
		type(orangePassword, pwd);
		}
	public void clickLogin() { 
		click(loginButton); 
		}
	public String getLoginError() {
		return getText(loginError);
		}
	
	
}