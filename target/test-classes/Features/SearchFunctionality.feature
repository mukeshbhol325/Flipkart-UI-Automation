Feature: To validate the Flipkart Application

Background:

Given Launch the Flipkart Application
When Close the popup
Then It should Navigate to the Home Page

@tc001
Scenario: To Validate the Search functionality

Given User enter the Text in the Search field
When Click the search button
Then It should navigate to the search result page and display the relevant details
Then Extract the Results and print in console
And Print the Third result and keep it in the console
And Select Minimum and Maximum Amount
And Select the Brand
And Select the Ram
And Select the Battery Capacity
Then It should display the Relevant result

@tc002@Regression
Scenario: To validate the Fashion Functionality

Given User to move the Fashion link
When Curser to move to the kids link
And Move to girls dress and click 
And Click the price high to low link
Then It should display the relevant details and title

@tc003
Scenario Outline: To validate Search functionality with different value

Given Enter the "<searchtext>" in the search field 
When click the search button 
Then It should navigate to the next page and display the corresponding page


Examples:
|searchtext|
|Mobile|
|Tv|
|Speaker|
|Shirt|

@tc004
Scenario: To validate upto functionality

Given User can move to the login link
When User can click the flipkart plus link
And Mouse move to the Home & Furniture link
And Going to click the wall lamp
And Scroll down the page and click one particular result
And Enter deliver pincode and click the check link
Then Pincode should be checked and displayed and verify the titles

@tc005
Scenario: To get the title and price from serach result

Given Enter the search text in the search field
When Click the search icon
Then It should run and show the search result

@tc006
Scenario: To test the search Functionality using excel

Given Enter Search text In the Search Fiels
When Click search Icon
Then It Should Display The Relevant Result
