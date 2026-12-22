package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class CartPage {
	
	private final By cartItems = By.className("cart_item");
	private final By itemName = By.className("inventory_item_name");
	private final By removeButton = By.className("btn_secondary");
	private final By checkoutButton = By.id("checkout");
	private final By continueShoppingButton = By.id("continue-shopping");
	private final WebDriver driver;
	
	CartPage( WebDriver driver){
		this.driver=driver;
	}
	
	public int getCartItemCount() {		
		return driver.findElements(cartItems).size();		
	}
	
	public boolean isProductInCart(String productName) {
		
		for(WebElement card : driver.findElements(cartItems)) {
			String name = card.findElement(itemName).getText();
			if(productName.equals(name)) {
				return true;
			}
		}
		
		return false;
	}
	
	public boolean removeItemFromCart(String productName) {
		
		for(WebElement card: driver.findElements(cartItems)) {
			if(card.findElement(itemName).getText().equals(productName)) {
				card.findElement(removeButton).click();
				return true;
			}
		}
		return false;
	}
	
	public void proceedToCheckout() {
		driver.findElement(checkoutButton).click();
	}
	
	public void continueShopping() {
		driver.findElement(continueShoppingButton).click();
	}
	
	

}
