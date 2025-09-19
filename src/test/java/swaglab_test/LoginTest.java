package swaglab_test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import swaglab_pages.LoginPage;

public class LoginTest extends BaseClass{

	@Test(groups= {"smoke"})
	public void LoginSuccessTest() {
		LoginPage lp = new LoginPage(driver);
		String uname = "standard_user";
		String pass = "secret_sauce";
		lp.LoginFunction(uname, pass);
		
		WebElement title = driver.findElement(By.cssSelector("span.title"));
		Assert.assertTrue(title.isDisplayed());
		Assert.assertEquals(title.getText(), "Products");
	}

	@Test
	public void LoginFailureTest() {
		LoginPage lp = new LoginPage(driver);
		String uname = "standard_user";
		String pass = "secret_sauces";
		lp.LoginFunction(uname, pass);
		
		lp.ValidateErrorMessage("Epic sadface: Username and password do not match any user in this service");
	}
	
	@Test
	public void LockedOutUserTest() {
		LoginPage lp = new LoginPage(driver);
		String uname = "locked_out_user";
		String pass = "secret_sauce";
		lp.LoginFunction(uname, pass);
		
		lp.ValidateErrorMessage("Epic sadface: Sorry, this user has been locked out.");
	}
}
