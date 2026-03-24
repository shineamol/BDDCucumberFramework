package PageObject;


import static org.junit.Assert.assertEquals;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import StepDefinition.Hooks;

public class DashboardPage extends Hooks{
    By DashboardTextLocator = By.xpath("//h6[text()=\"Dashboard\"]");
    
 	private  final Logger logger = LogManager.getLogger(DashboardPage.class);


    public void WelcomeLoginMessage(String dashboardText ) {
	     WebElement loggedInElement = driver.findElement(DashboardTextLocator);
	   
        assertEquals(dashboardText,loggedInElement.getText());
        logger.info( "Logged in successfully and dashboard page opened");
}
}
