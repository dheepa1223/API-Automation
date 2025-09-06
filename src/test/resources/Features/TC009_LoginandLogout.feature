@logout
Feature: Login and Logout Functionality via API

Scenario: Get User logtoken from login endpoint
  Given User add header
  When User add basic authentication for login
  And User send "POST" request for login endpoint
  Then User should verify the status code is 200
  And User should verify the login response body firstName present as "Dheepa" and get the logtoken saved

Scenario: Verify user logout the application through api
  Given User add header
  When User add basic authentication for login
  And User send "POST" request for login endpoint
  Then User should verify the status code is 200
  And User should verify the logout response message "You have logged out"
