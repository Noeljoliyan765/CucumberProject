Feature: Login page Automation of SauceDemo app
Scenario: Check login is successful with valid creds

Given User is on login page
When User enters valid "<username>" and "<password>"
And Clicks the login button
Then User is navigated to Home page
And Close the browser

Examples:
| username | password |
| standard_user | secret_sauce |

