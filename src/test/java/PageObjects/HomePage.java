package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	
	//Elemets 
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement lnkMyAccount;
	
	@FindBy(xpath="//a[normalize-space()='Login']")
	WebElement lnkLogin;
	
	@FindBy(xpath ="(//a[normalize-space()='Register'])[1]")
	WebElement lnkRegister;
	
	@FindBy(xpath ="(//a[normalize-space()='Logout'])[1]")
	WebElement BtnLogout;
	
	public void ClickMyAccount() {
		lnkMyAccount.click();
	}
	
	public void ClickLogin() {
		lnkLogin.click();
	}
	
	
	public void clcikRegister() {
		lnkRegister.click();
	}
	
	public void clickLogout() {
		BtnLogout.click();
	}
}
