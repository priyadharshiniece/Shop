Feature: To verify all the details in cart Page and user is able to sucefully place the order

Scenario Outline: To verify the same products is displayed in the cart page


Given user is on Shop Landing Page
When the user select any "<product>" in the list of items displayed
And click "Add to cart" button
Then the items added from the landing page should match the items in cart page
Examples:
|product             |
|Nokia lumia 1520    |
|Samsung galaxy s6   |


@First
Scenario Outline: To verify the delete button is working properly the cart page

Given user is on Shop Landing Page
When the user select any "<product>" in the list of items displayed
And click "Add to cart" button
And the items added from the landing page should match the items in cart page
And the user click on delete button for any "<product>"
Then the selected "<product>" should be deleted 
Examples:
|product             |
|Nokia lumia 1520    |


