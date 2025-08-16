Feature: Signup functionality
Scenario Outline: signup to application
Given user is at signup page
When user enters the name as "<name>" on form
And user select the slot number as <slotnumber>
And user select the gender as "<gender>"
Then user gets created

Examples:
| name | slotnumber | gender |
| Eder | 1 | Male |
| Ron | 2 | Male |
| Diana | 6 | Female |
| Alex | 8 | Male |

