Feature: Login functionality of orangeHRM

  Background: 
    Given User Navigates to OragneHRM Login Page title "OrangeHRM" should be correct
    
  Scenario: Verify Login With Valid Data
    When user enters username "Admin" and password "admin123"
    And user clicks on the login button
    Then Validate Dashboard Page is loaded and text "Dashboard"  be present 

  Scenario: Verify Login With InValid Data
    When user enters the username "Admin1" and password "admin1231"
    And user clicks on the login button
    Then User should see the error message "Invalid credentials"
    
   
