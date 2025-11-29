Feature: Login DataDriven with Excel

Scenario Outline: login DataDriven with Excel 
    Given the user is on nopcommerce login page 
    Then the user should redirected to the MyAccount Page by passing email and password with excel row "<row_index>"
    
    Examples:
      | row_index   |
      |           1 |
      |           2 |
      |           3 |
      |           4 |   
      |           5 |


