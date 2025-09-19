package swaglab_pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {
	WebDriver driver;
	
	@FindBy(id="user-name")
	WebElement userName;
	@FindBy(name="password")
	WebElement passWord;
	@FindBy(id="login-button")
	WebElement loginBtn;
	@FindBy(tagName="h3")
	WebElement error;
	
	public LoginPage(WebDriver p1) {
		driver = p1;
		PageFactory.initElements(driver, this); // @FindBy will only work when we call this method.	
	}
	
	public void LoginFunction(String uname, String pwd) {
		userName.sendKeys(uname);
		passWord.sendKeys(pwd);
		loginBtn.click();
	}
	
	public void ValidateErrorMessage(String errorMsg) {
		Assert.assertTrue(error.isDisplayed());
		Assert.assertEquals(error.getText(), errorMsg);
	}
}