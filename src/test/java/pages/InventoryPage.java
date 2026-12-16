package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
public class InventoryPage {
	
	
	private final WebDriver driver;
	private final By heading = By.className("title");
	private final By productCards = By.className("inventory_item");
	private final By productName = By.className("inventory_item_name");
	
	
	public InventoryPage(WebDriver driver){
		this.driver=driver;
	}
	
	public String getHeading() {
		
		return driver.findElement(heading).getText();
	}
	
	public List<String> getProductNames(){
		List<String> names = new ArrayList();
		
		for(WebElement card : driver.findElements(productCards)) {
			String name = driver.findElement(productName).getText();
			names.add(name);	
		}
	
		return names;
		
	}
	
	

}
