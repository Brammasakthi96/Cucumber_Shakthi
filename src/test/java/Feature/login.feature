Feature:
Demo Web Shop
Scenario Outline:
Add a product to the cart
Given User should navigate to the application
And User should login as "<email>" and "<password>"
And User search a "<product>"
When User add the product to the cart
Then The cart badge should be updated
Examples:
|email|password|product|
|greenwaynrjnmari1996@gmail.com|harshi|$25 Virtual Gift Card|
|harshaenikaliya@gmail.com|sivanya|Black & White Diamond Heart|