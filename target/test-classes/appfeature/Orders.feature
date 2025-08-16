Feature: Order information
Scenario: Fetch currently placed order information
Given user should be logged in
When user click on orders button
Then user redirects to orders page
When user click on current order
Then user should see current order information

Scenario: Fetch cancelled order
Given user should be logged in
When user click on orders button
Then user redirects to orders page
When user click on cancel order
Then user should see cancelled order information
