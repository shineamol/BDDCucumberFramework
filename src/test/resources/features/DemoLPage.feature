Feature: Login page forgot password link and OrangeHRM logo validation

    Background: 
    Given User Navigates to OragneHRM Login Page title "OrangeHRM" should be correct
    
     Scenario: Verify Forgot password link is clickable
    When user clicks on Forgot your password link 
    Then Reset password page should be opened and "Reset Password" text should be present
    
    Scenario: Verify orangeHRM logo is displayed
    Then User should able to see circle shape orangeHRM logo on page