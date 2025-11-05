Feature: To validate all the headers link in the Shop Home Page

@First
Scenario Outline: To validate Contact link in the shop headers

Given user is on Shop Landing Page
When user clicks the "Contact" button
Then dialogbox opens with the title "New message"
And user is able to enter "<Email>" "<name>" and "<Message>"
And verifies the "Thanks for the message!!"

Examples:
|Email           |name          |message             |
|test@gmail.com  |test          |Welciome to the shop|

@Second
Scenario: To validate About Us link in the shop headers

Given user is on Shop Landing Page
When user clicks the "About Us" button
Then dialogbox opens with the title "About us"
And user is able to close the "About us" dialog box

@Third
Scenario: To validate cart link in the shop headers

Given user is on Shop Landing Page
When user clicks the "cart" button
Then "Products" page should be displayed
And user is able to see "Place Order" button



Scenario: To validate Login link in the shop headers

Given user is on Shop Landing Page
When user clicks the "Login" button
Then dialogbox opens with the title "Log in"
And user is able to close the "Login" dialog box



Scenario: To validate Sign up link in the shop headers

Given user is on Shop Landing Page
When user clicks the "sign up" button
Then dialogbox opens with the title "Sign up"
And user is able to close the "Sign up" dialog box

@Five
Scenario: To validate Home link in the shop headers

Given user is on Shop Landing Page
When user clicks the "Home" button
Then "Product Store" page should be displayed
And user is able to see categories button