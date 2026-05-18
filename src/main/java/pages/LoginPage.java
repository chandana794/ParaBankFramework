package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(name = "username")
	WebElement usernameField;
	@FindBy(name = "password")
	WebElement passwordField;
	@FindBy(xpath="//input[@value='Log In']")
	WebElement LoginButton;
	@FindBy(xpath="//a[text()='Forgot login info?']")
	WebElement ForgotLoginInfo;
	@FindBy(xpath="//a[text()='Register']")
	WebElement Register;
	@FindBy(xpath="//p[@class='error']")
	WebElement LoginError;
	@FindBy(xpath="//p[@class='error']")
	WebElement unregisteredUserLoginError;
	@FindBy(xpath="//p[@class='error']")
	WebElement incorrectLoginError;
	@FindBy(xpath="//a[text()='Forgot login info?']")
	WebElement ForgotPassword;
	@FindBy(xpath ="//a[text()='Register']")
	WebElement UserRegister;
	
	WebDriver driver;
	
	//Constructor
	public LoginPage(WebDriver driver)//no return type for constructor
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	public void enterUsername(String username) {
		
		usernameField.sendKeys(username);
	}
	
	public void enterPassword(String password)
	{
		
		passwordField.sendKeys(password);
	}
	
	public void clickLogin()
	{
		LoginButton.click();
	}
	
	public void clickForgotLogin()
	{
		ForgotLoginInfo.click();
	}
	public void Register()
	{
		Register.click();
	}
	public String errorMessage()
	{
		return LoginError.getText();
	}
	public String errorMessageUnregisteredUser()
	{
		return unregisteredUserLoginError.getText();
	}
	public String incorrectLoginError()
	{
		return incorrectLoginError.getText();
		
	}
	
	public void forgotpassword()
	{
		ForgotPassword.click();
	}
	public void register()
	{
		UserRegister.click();
	}
}







