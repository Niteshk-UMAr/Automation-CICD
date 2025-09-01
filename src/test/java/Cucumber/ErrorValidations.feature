
@tag
Feature: Error Validations  
  I want to use this template for my feature file



  @ErrorValidations
  Scenario Outline: Error validations
    Given I landed on Ecommerce Page
    And Logged in with username <name> and password <password> 
    Then "Incorrect email or password." error message is displayed

    Examples: 
      | name                  | password   | 
      |niteshkumar09@gmail.com| Test@      | 
      