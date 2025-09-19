package swaglab_test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import swaglab_pages.LoginPage;
import swaglab_pages.ProductsPage;

public class ProductsTest extends BaseClass{
	@Test
	public void AddToCartTest() {
		LoginPage lp = new LoginPage(driver);
		String uname = "standard_user";
		String pass = "secret_sauce";
		lp.LoginFunction(uname, pass);
		
		WebElement title = driver.findElement(By.cssSelector("span.title"));
		Assert.assertTrue(title.isDisplayed());
		Assert.assertEquals(title.getText(), "Products");
		
		ProductsPage p1 = new ProductsPage(driver);
		String productName = "Sauce Labs Bolt T-Shirt";
		
		
		p1.AddToCart(productName);
		p1.ClickCart();
		p1.ValidateProductName(productName);
	}
}