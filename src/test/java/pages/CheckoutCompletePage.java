package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage {

	private WebDriver driver;
	private final By titleLocator = By.className("title");
	private final By backButton = By.className("back-to-products");

	public CheckoutCompletePage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getConfirmationHeading() {
		return driver.findElement(titleLocator).getText();
	}
	
	public void backToProducts() {
		driver.findElement(backButton).click();
	}
	
}
