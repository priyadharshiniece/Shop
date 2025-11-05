Feature: To verify the place order
Background:
#Scenario Outline: To verify the place order button in cart page

Given user is on Shop Landing Page
When the user select any prod in the list of items displayed
|Nokia lumia 1520|
And click "Add to cart" button
Then the items added from the landing page should match the items in cart page
And the user click on place order button and place order dialogbox opens


Scenario: To verify the error messages in place order 

And the user click on purchase button 
And "Please fill out Name and Creditcard." message is displayed



Scenario Outline: To verify the error messages in place order if the user does not enter credit card

And the user enters all details "<name>" "<country>" "<city>" "<month>" "<year>" excluding credit card
And the user click on purchase button
And "Please fill out Name and Creditcard." message is displayed
Examples:
|name|country   |city    |month   |year   |
|sfds|india     |chennai |may     |2009   |



Scenario Outline: To verify the error messages in place order if the user does not enter name

And the user enters all details "<country>" "<city>" "<card>" "<month>" "<year>" excluding name
And the user click on purchase button
And "Please fill out Name and Creditcard." message is displayed
Examples:
|country   |city    |card    |month   |year   |
|india     |chennai |34242424|may     |2009   |


Scenario Outline: To verify the sucessfull order


And the user enters all details "<name>" "<country>" "<city>" "<card>" "<month>" "<year>"
And the user click on purchase button 
And "Thank you for your purchase!" message should be dispalyed
And name and card number which user entered should match
Examples:
|name  |country   |city    |card    |month   |year   |
|vdvdss|india     |chennai |34242424|may     |2009   |

