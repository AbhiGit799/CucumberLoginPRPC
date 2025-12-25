Feature: Login PEGA PRPC Functionality
  Scenario Outline: PEGA PRPC Login Successful
    Given Operator is on the login page
     When Operator enter "<username>" and "<password>"
     And  Click on login button
     Then Operator "<username>" should logged in successfully
     When Operator click on logoff button
     Then Operator should be logged out
     And  Operator should close the browser

    Examples:
    |       username       |   password    |
    |   devimpl@hdfc.com   |    rules      |
