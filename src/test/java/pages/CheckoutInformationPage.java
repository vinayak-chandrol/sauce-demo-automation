package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutInformationPage {
	
	private final WebDriver driver;
	private final By firstNameInput = By.id("first-name");
	private final By lastNameInput = By.id("last-name");
	private final By postalCodeInput = By.id("postal-code");
	private final By submitButton = By.name("continue");
	private final By errorMessage = By.cssSelector("h3[data-test='error']");
	private final By cancelButton = By.name("cancel");
	
	
	public CheckoutInformationPage(WebDriver driver){		
		this.driver=driver;		
	}
		
	public void enterCustomerInformation(String firstName, String lastName, String postalCode) {
		
		driver.findElement(firstNameInput).sendKeys(firstName);
		driver.findElement(lastNameInput).sendKeys(lastName);
		driver.findElement(postalCodeInput).sendKeys(postalCode);
		
	}
	
	public void clickContinue() {
		driver.findElement(submitButton).click();
	}
	
	public String getErrorMessage() {	
		return driver.findElement(errorMessage).getText();	
	}
	
	public void clickCancel() {
			driver.findElement(cancelButton).click();
	}
	
	

}
