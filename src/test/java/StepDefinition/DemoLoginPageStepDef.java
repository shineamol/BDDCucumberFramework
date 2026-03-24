package StepDefinition;

import java.io.IOException;

import org.junit.Test;

import PageObject.DashboardPage;
import PageObject.DemoLoginPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import util.ReusableHelper;
import io.cucumber.java.en.Given;



	  public class DemoLoginPageStepDef {
		
		
		DemoLoginPage demologinpage = new DemoLoginPage();
		DashboardPage dashboardpage=new DashboardPage();
		
		@Given("User Navigates to OragneHRM Login Page title {string} should be correct")
		public void user_navigates_to_oragne_hrm_login_page_title_should_be_correct(String string) {
			demologinpage.ValidateTitle(string);
		}
	    @When("user enters username {string} and password {string}")
		public void user_enters_username_and_password(String string, String string2) {
			demologinpage.enterEmailAndPassword(string, string2);
		}
		@When("user enters the username {string} and password {string}")
		public void user_enters_the_username_and_password(String string, String string2) {
			demologinpage.enterEmailAndPassword(string, string2);
		}
		@When("user clicks on the login button")
		public void user_clicks_on_the_login_button() {
			demologinpage.clickLoginButton();
		}
		
		@Then("Validate Dashboard Page is loaded and text {string}  be present")
		public void validate_dashboard_page_is_loaded_and_text_be_present(String string) throws IOException {
			dashboardpage.WelcomeLoginMessage(string);
			ReusableHelper.captureScreenshot("DashboardPage_screenshot");
		}
		
		@Then("User should see the error message {string}")
		public void user_should_see_the_error_message(String string) throws IOException {
			demologinpage.UnsuccessfulLogin(string);
			ReusableHelper.captureScreenshot("InvalidCredentials_screenshot");
		}
		@When("user clicks on Forgot your password link")
		public void user_clicks_on_forgot_your_password_link() {
			demologinpage.forgotPasswordLink();
		
		}
		
		@Then("Reset password page should be opened and {string} text should be present")
		public void reset_password_page_should_be_opened_and_text_should_be_present(String string) throws IOException {
			demologinpage.resetPasswordPage(string);
			ReusableHelper.captureScreenshot("ResetPasswordPage_screenshot");
		}
		
		@Then("User should able to see circle shape orangeHRM logo on page")
		public void user_should_able_to_see_circle_shape_orange_hrm_logo_on_page() throws IOException {
			demologinpage.orangeHRMLogoDisplayed();
		
			ReusableHelper.captureScreenshot("Logo_screenshot");
		}
		



	}
		
