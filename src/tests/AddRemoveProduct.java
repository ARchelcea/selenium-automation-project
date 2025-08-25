package tests;

import org.json.JSONObject;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;

import base.BaseTest;
import pages.CartPage;
import pages.ProductsPage;
import utils.Reader;

public class AddRemoveProduct extends BaseTest {
	
	@Test @Ignore
	
	public void addProductToCart() {
		loginAndDismissAlert();
	    
	    String productsTitle = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
	    Assert.assertEquals("Products", productsTitle);

	    // Adaugare produs in cos
	    ProductsPage productsPage = new ProductsPage(driver);
	    productsPage.addFirstProductToCart();
	    productsPage.openCart();

	    // Verificare ca produsul exista in cos
	    boolean isProductDisplayed = driver.findElements(By.className("cart_item")).size() > 0;
	    Assert.assertTrue(isProductDisplayed);

	    // Verificare ca titlul paginii este "Your Cart"
	    String cartTitle = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
	    Assert.assertEquals("Your Cart", cartTitle);
	}
	
	@Test
	public void addAndRemoveProductFromCartAndCheckEmpty() {
		loginAndDismissAlert();

	    // Adaugare produs si deschidere cos
	    ProductsPage productsPage = new ProductsPage(driver);
	    productsPage.addFirstProductToCart();
	    productsPage.openCart();

	    // Remove produs
	    CartPage cartPage = new CartPage(driver);
	    cartPage.removeProduct();

	    // Verificare ca nu mai exista cart_item
	    boolean isCartEmpty = driver.findElements(By.className("cart_item")).size() == 0;
	    Assert.assertTrue(isCartEmpty);

	    // Verificare titlu pagina cart
	    String cartTitle = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
	    Assert.assertEquals("Your Cart", cartTitle);
	}



}
