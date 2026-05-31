Feature: Login

Scenario: Successful login  with valid credentials
     Given User launch chrome browser
     When user opens URL "http://admin-demo.nopcommerce.com/login"
     And user enters Email as "admin@yourstore.com" and Password as "admin"
     And click on Login
     Then page Title should be "Dashboard / nopCommerce administration"
     When User click on Log out link
     Then page Title should be "Your store.Login"
     And close browser
