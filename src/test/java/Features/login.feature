Feature:
Sauce Demo Application
Scenario:
Login should be failure
Given user should navigate to the application login1
And User enter username1 as GGgreenwaynrjnmari1996@gmail.com
And User enter password1 as saucedemo
When User click the login button1 button
But Login should be failure

Scenario:
Login should be success
Given user should navigate to the application login2
And User enter username2 as sathya natraj
And User enter password2 as saucedemo
When User click the login button2 button
Then Login should be success
