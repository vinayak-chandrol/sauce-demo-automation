package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {
	
	@Test()
	public void validLoginOpensProductsPage(){
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");
		
		InventoryPage inventoryPage = new InventoryPage(driver);
		String actualHeading =inventoryPage.getHeading();
		Assert.assertEquals(actualHeading,"Products");
		
	}
	
	@Test
	public void invalidPasswordShowsError() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","wrong_password");
		
		String acutalErrorMessage = loginPage.getErrorMessage();
		String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";
		Assert.assertEquals(acutalErrorMessage,expectedErrorMessage);
		
		
	}
}
