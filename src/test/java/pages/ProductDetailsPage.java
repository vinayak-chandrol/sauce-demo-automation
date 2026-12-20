package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ProductDetailsPage {
	
	private final WebDriver driver;
	private final By productName = By.className("inventory_details_name");
	private final By backButton = By.id("back-to-products");
	
	
	public ProductDetailsPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getProductName() {
		
		return driver.findElement(productName).getText();
		
	}
	
	public void backToProducts() {
		
	driver.findElement(backButton).click();
		return;
	}

}
