package tests;


import org.json.JSONObject;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.Reader;

public class Checkout extends BaseTest {

@Test @Ignore
public void checkoutWithEmptyFields() {
	loginAndDismissAlert();

    ProductsPage productsPage = new ProductsPage(driver);
    productsPage.addFirstProductToCart();
    productsPage.openCart();

    CartPage cartPage = new CartPage(driver);
    boolean isProductPresent = cartPage.isProductInCart();
    Assert.assertTrue(isProductPresent);

    cartPage.clickCheckout();

    CheckoutPage checkoutPage = new CheckoutPage(driver);
    checkoutPage.fillCheckoutForm("", "", "");
    checkoutPage.clickContinue();

    String errorMessage = driver.findElement(By.cssSelector("[data-test='error']")).getText();
    Assert.assertEquals("Error: First Name is required", errorMessage);

    String title = checkoutPage.getPageTitle();
    Assert.assertEquals("Checkout: Your Information", title);
}

@Test @Ignore //BUG 1
public void checkoutOver30CharactersFirstName() {
	loginAndDismissAlert();

    ProductsPage productsPage = new ProductsPage(driver);
    productsPage.addFirstProductToCart();
    productsPage.openCart();

    CartPage cartPage = new CartPage(driver);
    boolean isProductPresent = cartPage.isProductInCart();
    Assert.assertTrue(isProductPresent);

    cartPage.clickCheckout();

    // FirstName cu peste 30 caractere
    CheckoutPage checkoutPage = new CheckoutPage(driver);
    String longFirstName = "A".repeat(31);
    checkoutPage.fillCheckoutForm(longFirstName, "Robert", "123456");
    checkoutPage.clickContinue();

    String title = checkoutPage.getPageTitle();
    Assert.assertEquals("Checkout: Your Information", title);
}

@Test @Ignore //BUG 2
public void checkoutWithInvalidZipCode() {
    // Login si navigare pana in cart
	loginAndDismissAlert();

    ProductsPage productsPage = new ProductsPage(driver);
    productsPage.addFirstProductToCart();
    productsPage.openCart();

    CartPage cartPage = new CartPage(driver);
    boolean isProductPresent = cartPage.isProductInCart();
    Assert.assertTrue(isProductPresent);

    cartPage.clickCheckout();

    // Testare zip code invalid - peste 6 chars
    CheckoutPage checkoutPage = new CheckoutPage(driver);
    checkoutPage.fillCheckoutForm("Robert", "Andrei", "22vj#asd");
    checkoutPage.clickContinue();

    String title = checkoutPage.getPageTitle();
    Assert.assertEquals("Checkout: Your Information", title);
}
}


