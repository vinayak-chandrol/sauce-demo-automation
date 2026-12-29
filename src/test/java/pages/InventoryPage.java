package pages;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
public class InventoryPage {
	
	private final WebDriver driver;
	private final By heading = By.className("title");
	private final By productCards = By.className("inventory_item");
	private final By productName = By.className("inventory_item_name");
	private final By addToCartButton = By.className("btn_primary");
	private final By removeFromCartButton = By.className("btn_secondary");
	private final By sortDropdown = By.className("product_sort_container");
	private final By itemPrice = By.className("inventory_item_price");
			
	public InventoryPage(WebDriver driver){
		this.driver=driver;
	}
	
	public String getHeading() {
		
		return driver.findElement(heading).getText();
	}
	
	public int getProductsCount() {
		return driver.findElements(productCards).size();
	}
	
	//method to get all the products name 
	
	public List<String> getProductNames(){
		List<String> names = new ArrayList<>();
		
		for(WebElement card : driver.findElements(productCards)) {
			String name = card.findElement(productName).getText();
			names.add(name);	
		}
	
		return names;
		
	}	
	
	//method to add a product into the cart
	public void addProductToCart(String productToAdd) {
		
		for(WebElement card : driver.findElements(productCards)) {
			if(productToAdd.equals(card.findElement(productName).getText())) {
				card.findElement(addToCartButton).click();
				return ;
			}
		}
		
		throw new NoSuchElementException(
				"Product not Found: "+ productToAdd
		);
		
	}
	
	//method to add a product into the cart
		public void removeProductFromCart(String productToRemove){
			
			for(WebElement card : driver.findElements(productCards)) {
				if(productToRemove.equals(card.findElement(productName).getText())) {
					card.findElement(removeFromCartButton).click();
					return ;
				}
			}
			
			throw new NoSuchElementException(
					"Product not Found: "+ productToRemove
			);
			
		}
		
		//method to sort the product list
		
		public void sortProducts(String choice) {
			
			WebElement sort = driver.findElement(sortDropdown);
			Select select = new Select(sort);
			
			select.selectByVisibleText(choice);
			return;
		}
		
		public List<BigDecimal> getProductPrices() {
			
			List<BigDecimal> prices = new ArrayList<>();
			
			for(WebElement card : driver.findElements(productCards)){
				String priceString = card.findElement(itemPrice).getText();
				String price = priceString.replace("$","").trim();
				
				prices.add(new BigDecimal(price));
			}
			
			return prices;			
		}
	
		
		public void openProductDetails(String product) {
			
			for(WebElement card : driver.findElements(productCards)) {			
				WebElement productElement = card.findElement(productName);				
				if(product.equals(productElement)) {
					productElement.click();
					return;
				}
			}			
			throw new NoSuchElementException(
					"No product found "+product
					);
		}


}
