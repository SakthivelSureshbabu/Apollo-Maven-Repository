Feature: Check cart
Scenario: Check if cart empty after deletion
Given User is present in the "https://www.apollopharmacy.in/" main page
When User navigates and clicks on the respiratory icon
And User clicks on the benefits expand button
And clicks on the respiratory care checkbox
When User clicks on the Lung Detox product
Then User should be able to navigate to the product detail page
When User clicks on the change button
Then the location option window should be displayed
When User changes the location to "560068"
Then location should be changed in the product detail page
When User clicks on add to cart button and choose quantity
And clicks on the cart symbol
Then User should be in the checkout page
When patient clicks on the delete icon
Then the cart should be empty
