package StepDefinitions;

import java.util.Map;

import org.openqa.selenium.WebDriver;

import Factory.BaseClass;
import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;
import PageObjects.MyAccount;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class AccountRegistraion {
   
	 WebDriver driver;
	 HomePage hp;
	 AccountRegistrationPage ar;
	 MyAccount ma;
	@Given("user click on Accountregistration Page")
	public void user_click_on_accountregistration_page() {
		BaseClass.getLogger().info("Goto my account-->Click on Login.. ");
    	hp=new HomePage(BaseClass.getDriver());
    	hp.ClickMyAccount();
    	hp.clcikRegister();
	}

	@When("user enter all account details")
	public void user_enter_all_account_details(io.cucumber.datatable.DataTable dataTable) {
		Map<String,String> dataMap= dataTable.asMap(String.class,String.class);
		
		ar=new AccountRegistrationPage(BaseClass.getDriver());
		ar.setfirstname(dataMap.get("firstname"));
		ar.setlastname(dataMap.get("lastname"));
		ar.setemail(BaseClass.randomeNumber()+"@gmail.com");
		ar.settelephone(dataMap.get("telephone"));
		ar.setpassword(dataMap.get("password"));
		ar.setcnfpassword(dataMap.get("password"));
		
		
		
	   
	}
	@When("user click on privacy policy and continue button")
	public void user_click_on_privacy_policy_and_continue_button() {
	   ar.clickCheckBoxAR();
       ar.clcikcontinueAr();
	}

	@Then("user should see the Account registration confirmation message")
	public void user_should_see_the_account_registration_confirmation_message() {
		ma=new MyAccount(BaseClass.getDriver());
	    
	    Assert.assertEquals(ma.getconfirmAccountPage(), "Your Account Has Been Created!");
	}



}
