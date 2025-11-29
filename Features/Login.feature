Feature: user login 

 Scenario:  user successfully login with valid cerendials 
    Given the user is on nopcommerce login page 
    When user enter valid ceredentials (username: "asiroopa@gmail.com" ,password: "Sudheer@123")
    And user click on Login 
    Then the user should br redirected to the MyAccount Page 

    
    #Scenario Outline: successfully login with the different ceredentials 
           #Given the user is on nopcommerce login page 
          #When user enter valid ceredentials email as<email> and password <password>
           #And user click on Login 
           #Then the user should br redirected to the MyAccount Page 
  ##Examples:
   #| email                       | password |
   #| asiroopa@gmail.com          |Sudheer@123 |
   #| wqeiugd@gmail.com           |jqwdbhuqw@123 |