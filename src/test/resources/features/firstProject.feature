#@SmokeTest
#Feature: Application Login
#
#  @SmokeTest
#  Scenario: [1] Admin Page default login
#    Given user is on NetBanking landing page
#    When user login into application with admin and password 1234
#    Then Home Page is displayed
#    And cards are displayed
#
#  Scenario Outline: User Page default login
#    Given user is on NetBanking landing page
#    When user login into application with <UserName> and password <Password> combination
#    Then Home Page is displayed
#    And cards are displayed
#
#    Examples:
#      | UserName   | Password |
#      | debituser  | 1234     |
#      | credituser | 1234     |
#
#  Scenario: User Page default Sign up
#    Given User is on practice landing page
#    When user sign up into application
#    |sadia|
#    |khan |
#    |8897001808|
#    |contact@gmail.com|
#    Then Home Page is displayed
#    And cards are displayed
#
#
#
#
#
