package StepDefinitions;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;

import Factory.BaseClass;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccount;
import Utilities.DataReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class login {
     WebDriver driver;
	 HomePage hp;
     LoginPage lp;
     MyAccount ma;
     
     
    List<HashMap<String,String>> datamap;
	@Given("the user is on nopcommerce login page")
	public void clickonlogin() {

		BaseClass.getLogger().info("Goto my account-->Click on Login.. ");
    	hp=new HomePage(BaseClass.getDriver());
    	hp.ClickMyAccount();
        hp.ClickLogin();
    	
	}

	@When("user enter valid ceredentials \\(username: {string} ,password: {string})")
	public void enterlogindetails(String email, String password) {
	BaseClass.getLogger().info("enter username and password ");
	
	lp=new LoginPage(BaseClass.getDriver());
	lp.setemail(email);
	lp.setPassword(password);
			
	}

	@When("user click on Login")
	public void user_click_on_login() {
		lp.clickLogin();
		BaseClass.getLogger().info("user is clicked in the login button");
	}

	@Then("the user should br redirected to the MyAccount Page")
	public void the_user_should_br_redirected_to_the_my_account_page() {
		ma=new MyAccount(BaseClass.getDriver());
	    boolean myaccountlogo=ma.myaccountisdisplayed();
	    Assert.assertEquals(myaccountlogo, true);
	}
	

    @Then("the user should redirected to the MyAccount Page by passing email and password with excel row {string}")
      public void the_user_should_redirected_to_the_my_account_page_by_passing_email_and_password_with_excel_row(String rows) throws IOException {
    	
    	
    	try {
    		datamap = DataReader.data(System.getProperty("user.dir")+"\\testData\\Opencart_LoginData.xlsx", "Sheet1");
    	}catch(IOException e) {
    		e.printStackTrace();
    	}
    	
    	int index =Integer.parseInt(rows)-1;
    	String email=datamap.get(index).get("username");
    	String pwd=datamap.get(index).get("password");
    	String exp=datamap.get(index).get("res");
    	lp=new LoginPage(BaseClass.getDriver());
    	lp.setemail(email);
    	lp.setPassword(pwd);
    	
    	lp.clickLogin();
    	
    	ma=new MyAccount(BaseClass.getDriver());
    	try {
    		boolean myaccountlogo=ma.myaccountisdisplayed();
    		System.out.println("target page "+myaccountlogo);
    		if(exp.equalsIgnoreCase("valid")) {
    			if(myaccountlogo==true) {
    				 MyAccount ma=new MyAccount(BaseClass.getDriver());
    				 hp=new HomePage(BaseClass.getDriver());
    			    	hp.ClickMyAccount();
    			    	hp.clickLogout();
    			    	Assert.assertTrue(true);
    			}
    			else {
    				Assert.assertTrue(false);
    			}
    		}
    		if(exp.equalsIgnoreCase("Invalid")) {
    			if(myaccountlogo==true) {
    				 MyAccount ma=new MyAccount(BaseClass.getDriver());
    				 hp=new HomePage(BaseClass.getDriver());
    			    	hp.ClickMyAccount();
    			    	hp.clickLogout();
    			    	Assert.assertTrue(true);
    			}
    			else {
    				Assert.assertTrue(false);
    			}
    	}
	    
     }
    	catch(Exception e) {
    		Assert.assertTrue(false);
    	}

    }

}
