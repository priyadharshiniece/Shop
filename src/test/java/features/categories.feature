Feature: To verify the categories 

Scenario: To verify only mobile phones are displayed 

Given user is on Shop Landing Page
When the user clicks on "Phones" under Categories 
Then only mobile phones are displayed

Scenario: To verify only laptops are displayed 

Given user is on Shop Landing Page
When the user clicks on "Laptops" under Categories 
Then only laptops are displayed

Scenario: To verify only monitors are displayed 

Given user is on Shop Landing Page
When the user clicks on "Monitors" under Categories 
Then only monitors are displayed

@first
Scenario Outline: To verify the same product is displayed in landing page and product details page

Given user is on Shop Landing Page
When the user select any "<product>" in the list of items displayed
Then the same product should be displayed on the product details page
And click "Add to cart" button

Examples:
|product             |
|Nokia lumia 1520    |