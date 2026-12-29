package tests;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.InventoryPage;
import pages.LoginPage;

public class InventoryTest extends BaseTest{
	
	@Test(priority=1)
	public void inventoryPageLoadsSuccessfully() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		
		InventoryPage inventoryPage = new InventoryPage(driver);
		String actualHeading = inventoryPage.getHeading();
		
		Assert.assertEquals(actualHeading,"Products");
	}
	
	@Test(priority=1)
	public void verifyProductCount() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		
		InventoryPage inventoryPage = new InventoryPage(driver);
		int actualCount = inventoryPage.getProductsCount();
		Assert.assertEquals(actualCount,6);
	}
	
	@Test(priority=1)
	public void verifyAddToCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		InventoryPage inventoryPage = new InventoryPage(driver);
		inventoryPage.addProductToCart("Sauce Labs Backpack");
		System.out.println("added to cart");		    
	}
	
	@Test(priority=1)
	public void verifyRemoveFromCart() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		InventoryPage inventoryPage = new InventoryPage(driver);
		inventoryPage.addProductToCart("Sauce Labs Backpack");
		System.out.println("added to cart");	
		inventoryPage.removeProductFromCart("Sauce Labs Backpack");
		System.out.println("removed from cart");	    
	}
	
	@Test(priority=1)
	public void verifySorting() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user","secret_sauce");
		InventoryPage inventoryPage = new InventoryPage(driver);
		inventoryPage.sortProducts("Name (Z to A)");
		
		inventoryPage.sortProducts("Name (A to Z)");
		List <String> actual = inventoryPage.getProductNames();
		List <String> expected = new ArrayList<>(actual);
		Collections.sort(expected);
		Assert.assertEquals(actual,expected);
		
		
		
	}
}
