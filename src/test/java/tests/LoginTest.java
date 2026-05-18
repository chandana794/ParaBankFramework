package tests;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.LoginPage;
import base.BaseClass;
import Util.DataRead;
@Listeners(Util.TestListener.class)
public class LoginTest extends BaseClass{
		
	LoginPage LP ;
	
	@BeforeMethod//testng executes BaseClass @BeforeMethode first and then LoginTest @BeforeMethode as this is subclass(Top-dowm approach)
	public void InitilizeObjects()
	{
		
		LP= new LoginPage(driver.get());	
		
	}
	SoftAssert softassert = new SoftAssert();
	
    @Test(dataProvider="UserNameOnly",dataProviderClass=DataRead.class)	
	public void LoginWithUserNameOnly(int row,String TestcaseName, String UserName, String Password) throws IOException
	{
    	try {
    	LP.enterUsername(UserName);
    	LP.clickLogin();
    	String ErrorMessage=LP.errorMessage();
    	softassert.assertEquals(ErrorMessage, "Please enter a username and password.");
        softassert.assertAll();
        DataRead.Excelwrite(row, 5, TestcaseName+"PASS");//concatinating test case name with results and writing back to excel
        
    	}
    	catch(AssertionError | Exception e)
    	{
    		DataRead.Excelwrite(row,5, TestcaseName+"FAIL");
    		throw e;
    	}
    	
	}
    @Test(dataProvider="PasswordOnly",dataProviderClass=DataRead.class)
	public void LoginWithPasswordOnly(int row,String TestcaseName, String UserName, String Password) throws IOException
	{
    	try {
		LP.enterPassword(Password);
		LP.clickLogin();
		String ErrorMessage = LP.errorMessage();
		softassert.assertEquals(ErrorMessage, "Please enter a username and password.");
		softassert.assertAll();
		DataRead.Excelwrite(row, 5, TestcaseName+"PASS");
    	}
    	catch(AssertionError | Exception e)
    	{
    		DataRead.Excelwrite(row,5, TestcaseName+"FAIL");
    		throw e;
    	}
	}
    @Test()
	public void LoginWithWrongUserName()
	{
		LP.enterUsername("chand");
		LP.enterPassword("Chandu@12");
		LP.clickLogin();
		String ErrorMessage=LP.incorrectLoginError();
		System.out.println("the error message received is"+ErrorMessage);
		softassert.assertEquals(ErrorMessage, "The username and password could not be verified.");
		softassert.assertAll();
	}
    @Test()
	public void LoginWithWrongPassword()
	{
		LP.enterUsername("chandana");
		LP.enterPassword("Chandu");
		LP.clickLogin();
		String ErrorMessage=LP.incorrectLoginError();
		System.out.println("the error message received is"+ErrorMessage);
		Assert.assertEquals(ErrorMessage, "The username and password could not be verified.");
	}
    @Test()
	public void LoginWithNoUserNamePassword()
	{
		LP.enterUsername("");
		LP.enterPassword("");
		LP.clickLogin();
		String ErrorMessage=LP.errorMessage();
	}
    @Test()
	public void LoginWithWrongUserNameAndPasswordOnly()
	{
    	LP.enterUsername("chand");
		LP.enterPassword("Chandu@");
		LP.clickLogin();
		String ErrorMessage=LP.incorrectLoginError();
		Assert.assertEquals(ErrorMessage, "The username and password could not be verified.");
	}
    @Test()
    public void LoginWithUnregisteredUserNameAndPassword()
	{
    	LP.enterUsername("Udbhav");
		LP.enterPassword("Udbhav@12");
		LP.clickLogin();
		String ErrorMessage = LP.errorMessageUnregisteredUser();
		Assert.assertEquals(ErrorMessage, "The username and password could not be verified.");
		System.out.println("Unregestered user");
	}
    @Test()
    public void LoginWithRightUserNameAndPasswordOnly() throws InterruptedException
	{
    	Thread.sleep(20);
    	
    	LP.enterUsername("chandana");
    	
		LP.enterPassword("Chandu@12");
		LP.clickLogin();
		String title=driver.get().getTitle();
		if(driver.get().getTitle().equals("ParaBank | Accounts Overview"))
		{
			System.out.println("Login successful");
		}
	
	}
    public void forgotlogininfo()
    {
    	LP.forgotpassword();
    }
    public void userRegister()
    {
    	LP.register();
    }
 //   @Test()
//    public void ForGotPassword()
//	{
//		
//	}
//    @Test()
//    public void ConcentBeforeLogin()
//	{
//		
//	}

}
