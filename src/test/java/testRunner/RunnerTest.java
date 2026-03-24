package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions (
		features = "classpath:features"   ,glue={"StepDefinition"},
		plugin = { "pretty", "html:cucumber-reports/cucumber-reports.html","io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
		monochrome=true
		  	
		)
public class RunnerTest {
	

}                                                                                                                

