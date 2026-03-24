package PageObject;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import StepDefinition.Hooks;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;


public class DemoLoginPage extends Hooks {

	     By loginButtonLocator = By.xpath("//button[@type=\"submit\"]");
	     By emailInputLocator = By.xpath("//input[@name=\"username\"]");
	     By passwordInputLocator = By.xpath("//input[@name=\"password\"]");
	     By errorMessageLocator = By.xpath("//p[text()=\"Invalid credentials\"]");
	     By forgotPasswordLinkLocator = By.xpath("//div[@class=\"orangehrm-login-forgot\"]//p");
	     By ResetPasswordTextLocator = By.xpath("//h6[text()=\"Reset Password\"]");
	     By OrangeHRMLogoLocator= By.xpath("//div[@class=\"orangehrm-login-logo\"]");

	 	private  final Logger logger = LogManager.getLogger(DemoLoginPage.class);


		public void ValidateTitle(String title)
		{
			Assert.assertEquals(title,driver.getTitle());
		}
		 public void clickLoginButton() {
	      driver.findElement(loginButtonLocator).click();
	  	  logger.info( "Click on login Button");
	      
	    }
		

	    public  void enterEmailAndPassword(String username, String password) {
	        driver.findElement(emailInputLocator).sendKeys(username);
	        driver.findElement(passwordInputLocator).sendKeys(password);
	        logger.info( "Enter username and password");
	    }

	    
	    public void UnsuccessfulLogin(String errorMessage) {
	    WebElement errorMessageElement = driver.findElement(errorMessageLocator);
      
	    Assert.assertEquals(errorMessage,  errorMessageElement.getText());
        logger.info( "Unsuccessful login with invalid data");

	    }
	    
	    
	    public void forgotPasswordLink() {
       driver.findElement(forgotPasswordLinkLocator).click();
       logger.info( "Click on forgotpassword link");
	    }
	    
	    public void resetPasswordPage(String resetText)
	    {
	    	String actualResetText = driver.findElement(ResetPasswordTextLocator).getText();	
	    	Assert.assertEquals(resetText,actualResetText);
	    	logger.info( "Reset Password Page is opened");

	    }
	    public void orangeHRMLogoDisplayed()
	    {
	    	boolean logo= driver.findElement(OrangeHRMLogoLocator).isDisplayed();
	    	Assert.assertTrue(logo);
	    	//Assert.assertFalse(logo);
	    	logger.info( "OrangeHRM Logo is displayed");

	    }
	  
	}
