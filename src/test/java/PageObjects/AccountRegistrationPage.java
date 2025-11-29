package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
       public AccountRegistrationPage(WebDriver driver) {
    	   super(driver);
    	   
       }
       
       @FindBy(xpath ="(//input[@id='input-firstname'])[1]")
       WebElement txtfirstname;
       
       @FindBy(xpath ="//input[@id='input-lastname']")
       WebElement txtLastName;
       
       @FindBy(xpath ="(//input[@id='input-email'])[1]")
       WebElement txtemail;
       
       @FindBy(xpath ="//input[@id='input-telephone']")
       WebElement txttelephone;
       
       @FindBy(xpath ="//input[@id='input-password']")
       WebElement txtpassword ;
       
       @FindBy(xpath ="//input[@id='input-confirm']")
       WebElement txtcfmpassword ;
       
       @FindBy(xpath ="(//input[@name='agree'])[1]")
       WebElement Archeckbox;
       
       @FindBy(xpath ="//input[@value='Continue']")
       WebElement btncontinueAr;
       
       
       public void setfirstname(String firstname) {
    	   txtfirstname.sendKeys(firstname);
       }
       
       public void setlastname (String lastname) {
    	   txtLastName.sendKeys(lastname);
       }
       
       public void setemail(String email ) {
    	   txtemail.sendKeys(email);
       }
       public void settelephone(String phone) {
    	   txttelephone.sendKeys(phone);
       
       }
       public void setpassword(String password ) {
    	   txtpassword.sendKeys(password);
       }
       public void setcnfpassword(String cnfpassword ) {
    	   txtcfmpassword.sendKeys(cnfpassword);
       }
       
       public void clickCheckBoxAR() {
    	   Archeckbox.click();
       }
       
       public void clcikcontinueAr() {
    	   btncontinueAr.click();
       }
       
       
}
