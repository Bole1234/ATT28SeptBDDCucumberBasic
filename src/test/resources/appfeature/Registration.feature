Feature: opening bank account
Scenario: opening bank account with nominee
Given user is at account page
When user enters the following data
| firstname | lastname | email | phone |
| Erin | Smith | erin.smith@gmail.com | 9988776655 |
| Robert | Jackson | robertjackson@gmail.com | 9876543210 |
And user click on submit button
Then application should get submitted 

