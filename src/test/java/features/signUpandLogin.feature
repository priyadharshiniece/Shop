Feature: To validate Signup and Login features

Scenario: To verify the error message if user does not enter username and password in Signup

Given user is on Shop Landing Page
When user clicks the "sign up" button
And User clicks on "Signup" button
Then the message "Please fill out Username and Password." 

Scenario Outline: To verify the error message if user enters only username in Signup

Given user is on Shop Landing Page
When user clicks the "sign up" button
And user enters valid "<username>" in the "username" textbox 
And User clicks on "Signup" button
Then the message "Please fill out Username and Password." 
Examples:
|username |
|test     |

Scenario Outline:  To verify the error message if user enters only password in Signup

Given user is on Shop Landing Page
When user clicks the "sign up" button
And user enters valid "<password>" in the "password" textbox 
And User clicks on "Signup" button
Then the message "Please fill out Username and Password."
Examples:
|password |
|test 123 |
@five
Scenario Outline:  To verify the error message if user enters alredy existing username is displayed

Given user is on Shop Landing Page
When user clicks the "sign up" button
And user enters valid "<username>" in the "username" textbox
And user enters valid "<password>" in the "password" textbox
And User clicks on "Signup" button
Then the message "This user already exist."
Examples:
|username |password |
|sssss123 |test123  |


Scenario Outline: To verify the sucessful message for signup

Given user is on Shop Landing Page
When user clicks the "sign up" button
And user enters valid "<username>" in the "username" textbox
And user enters valid "<password>" in the "password" textbox
And User clicks on "Signup" button
Then the message "Sign up successful."
Examples:
|username  |password |
|ssssss073 |test123  |

Scenario: To verify the error message if user does not enter username and password in Login

Given user is on Shop Landing Page
When user clicks the "Login" button
And User clicks on "Login" button
Then the message "Please fill out Username and Password."


Scenario Outline: To verify the error message if user enters wrong password in Login

Given user is on Shop Landing Page
When user clicks the "Login" button
And user enters valid "<username>" in the "Loginusername" textbox
And user enters valid "<password>" in the "Loginpassword" textbox
And User clicks on "Login" button
Then the message "Wrong password."
Examples:
|username |password |
|ssssss073|dsdasf   |


Scenario Outline: To verify the error message if user enters invalid username in Login

Given user is on Shop Landing Page
When user clicks the "Login" button
And user enters valid "<username>" in the "Loginusername" textbox
And user enters valid "<password>" in the "Loginpassword" textbox
And User clicks on "Login" button
Then the message "User does not exist."
Examples:
|username |password |
|sssss1233|test123  |


Scenario Outline: To verify the sucessful Login

Given user is on Shop Landing Page
When user clicks the "Login" button
And user enters valid "<username>" in the "Loginusername" textbox
And user enters valid "<password>" in the "Loginpassword" textbox
And User clicks on "Login" button
Then "Welcome <username>" is displayed
Examples:
|username |password |
|sssss123 |test123  |


Scenario Outline: To verify the logout

Given user is on Shop Landing Page
When user clicks the "Login" button
And user enters valid "<username>" in the "Loginusername" textbox
And user enters valid "<password>" in the "Loginpassword" textbox
And User clicks on "Login" button
And User clicks on "logout" button
Then user should be logged out sucessfully
Examples:
|username |password |
|sssss123 |test123  |