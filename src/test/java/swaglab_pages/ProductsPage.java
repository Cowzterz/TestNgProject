package swaglab_pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductsPage {
	WebDriver driver;
	
	@FindBy(id="shopping_cart_container")
	WebElement cart;
	
	@FindBy(id="item_1_title_link")
	WebElement itemName;
	
	public ProductsPage(WebDriver p1) {
		driver = p1;
		PageFactory.initElements(driver, this); // @FindBy will only work when we call this method.	
	}
	
	public void AddToCart(String product) {
		String locator = "//div[contains(text(), 'placeholder')]//following::button[1]";
		locator = locator.replace("placeholder", product);
		WebElement addToCartBtn = driver.findElement(By.xpath(locator));
		addToCartBtn.click();
	}
	public void ClickCart() {
		cart.click();
	}
	
	public void ValidateProductName(String name) {
		Assert.assertTrue(itemName.isDisplayed());
		Assert.assertEquals(itemName.getText(), name);
	}
}
