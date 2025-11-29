package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccount extends BasePage{

	
	public MyAccount(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="(//h2[normalize-space()='My Account'])[1]")
	WebElement Myaccountpage;
	
	
	@FindBy(xpath ="(//h1[normalize-space()='Your Account Has Been Created!'])[1]")
	WebElement confirmmsg;
	
	public boolean myaccountisdisplayed() {
		return Myaccountpage.isDisplayed();
	}
	
	public String getconfirmAccountPage() {
		try {
		return confirmmsg.getText();
		}catch(Exception e) {
			return(e.getMessage());
		}
		
		
	}
}
