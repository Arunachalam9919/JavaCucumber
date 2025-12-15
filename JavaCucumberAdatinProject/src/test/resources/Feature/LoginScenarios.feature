Feature: All login scenarios

  Scenario Outline: validate login with valid id and password
    Given User is on adatin login page
    ##                     test data
    When user enter valid userID "<user_id>"
    ##                     test data
    And user enter valid pass data "<password>"
    And user  click the login button
    Then user validate the sucess "<message>"

    Examples: 
      | user_id    | password   | message           |
      | Arun161298 | Testing123 | Hello Arun161298! |
      | Arun161298 | Testing123 | Hello Arun161298! |
