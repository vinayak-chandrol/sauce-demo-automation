package pages;

import java.math.BigDecimal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverViewPage {
	
	private final WebDriver driver;
	private final By itemSubtotal = By.className("inventory_item_price");
	private final By taxSubtotal = By.className("summary_tax_label");
	private final By total = By.className("summary_total_label");
	private final By finishButton = By.id("finish");
	
	public CheckoutOverViewPage(WebDriver driver) {
		this.driver=driver;
	}
	
	public BigDecimal getItemSubtotal() {
	    String label = driver.findElement(itemSubtotal).getText(); // "Item total: $29.99"
	    String amount = label.substring(label.indexOf('$') + 1);   // "29.99"
	    return new BigDecimal(amount);                             // 29.99
	}
	
	public BigDecimal getItemTax() {
		String taxLabel = driver.findElement(taxSubtotal).getText();
		String taxAmount = taxLabel.substring(taxLabel.indexOf('$')+1);
		return new BigDecimal(taxAmount);
	}

	public BigDecimal getOrderTotal() {
		String totalLabel = driver.findElement(total).getText();
		String totalAmount = totalLabel.substring(totalLabel.indexOf('$')+1);
		return new BigDecimal(totalAmount);
	}
	
	public void finishOrder() {
		driver.findElement(finishButton).click();
	}
}
