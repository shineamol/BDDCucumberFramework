package StepDefinition;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.Duration;

//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.apache.log4j.Logger;  
//import org.apache.log4j.xml.DOMConfigurator;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import util.PropertiesClass;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class Hooks {
   // static Logger logger = Logger.getLogger(Hooks.class);  
	private static final Logger logger = LogManager.getLogger(Hooks.class);
    
public static  WebDriver driver;// declaration 
    

	@Before
	public void beforeScenario() throws IOException
	{
		String browser = PropertiesClass.getValueBykey("browser");
		String url = PropertiesClass.getValueBykey("url");
		  // WebDriverManager.chromedriver().setup();
         if(browser.equalsIgnoreCase("chrome"))
         {
		   driver = new ChromeDriver(); 
		   logger.info("Open the chrome Browser ");
         }
         else if(browser.equalsIgnoreCase("edge"))
         {
  		   driver = new EdgeDriver(); 
		   logger.info("Open the edge Browser ");
         }
         else if(browser.equalsIgnoreCase("firefox"))
         {
    		   driver = new FirefoxDriver(); 
    		   logger.info("Open the firebox Browser ");
         }
    
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		   driver.get(url);	
	}
	

	@After
	public void afterScenario(Scenario scenario) throws Throwable
	{
		if(scenario.isFailed()) {
		byte[] screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
		ByteArrayInputStream inputStream=new ByteArrayInputStream(screenshot);
		Allure.addAttachment("Failed screenshot", inputStream);
		}
		driver.quit();
		logger.info("Close the Browser ");
	}
	


	}