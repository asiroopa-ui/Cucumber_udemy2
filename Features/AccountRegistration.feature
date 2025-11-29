Feature: Account Registration

Scenario: Check Account Registration is successfull
      Given user click on Accountregistration Page 
      When user enter all account details 
         | firstname  | List       |
         | lastname   | asi        |
         | telephone  | 94919028102 |
         | password   | welcome@1123 | 
         
       And user click on privacy policy and continue button
       Then  user should see the Account registration confirmation message 
         
         
       