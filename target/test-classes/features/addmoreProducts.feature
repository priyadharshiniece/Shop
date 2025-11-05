Feature: To verify adding more products
Scenario Outline: To  add more products to cart

Given user is on Shop Landing Page
When the user select any product in the list of items displayed
Then the items added from the landing page should match the items in cart page
And the user click on place order button and place order dialogbox opens
And the user enters all details "<name>" "<country>" "<city>" "<card>" "<month>" "<year>"
And the user click on purchase button 
And "Thank you for your purchase!" message should be dispalyed
And name and card number which user entered should match
Examples:
|name  |country   |city    |card    |month   |year   |
|vdvdss|india     |chennai |34242424|may     |2009   |