Feature: Manage profile functinality
Background: 
Given I have logged into the application
And I am at home page

Scenario: Addition of Profile
When I click on add button
Then profile should get added

Scenario: Updation of profile
When I click on edit button
And I enter the data
Then profile should get added

Scenario: Deletion of profile
When I click on delete button
Then profile should get deleted

