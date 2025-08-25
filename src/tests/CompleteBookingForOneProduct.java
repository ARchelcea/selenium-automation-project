package tests;


import org.json.JSONObject;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;

import base.BaseTest;
import pages.CartPage;
import pages.CheckoutCompletePage;
import pages.CheckoutOverviewPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductDetailsPage;
import pages.ProductsPage;
import utils.Reader;

public class CompleteBookingForOneProduct extends BaseTest {

@Test
public void bookingOneProduct() {
	loginAndDismissAlert();

    // Deschide detalii produs
    ProductsPage productsPage = new ProductsPage(driver);
    productsPage.openFirstProductDetails();

    ProductDetailsPage productDetailsPage = new ProductDetailsPage(driver);

    String expectedProductName = productDetailsPage.getProductName();
    String expectedProductPrice = productDetailsPage.getProductPrice();
    String expectedProductDescription = productDetailsPage.getProductDescription();

    // Adaugă produsul în coș
    productDetailsPage.addToCart();
    productDetailsPage.openCart();

    // Verificare produs în coș
    CartPage cartPage = new CartPage(driver);
    Assert.assertTrue(cartPage.isProductInCart());

    // Checkout
    cartPage.clickCheckout();

    CheckoutPage checkoutPage = new CheckoutPage(driver);
    checkoutPage.fillCheckoutForm("Robert", "Andrei", "400001");
    checkoutPage.clickContinue();

    // Overview
    CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);

    Assert.assertEquals(expectedProductName, overviewPage.getProductName());
    Assert.assertEquals("Total: $32.39", overviewPage.getTotal()); // adapt dacă totalul se schimbă
    overviewPage.clickFinish();

    // Confirmare finală
    CheckoutCompletePage completePage = new CheckoutCompletePage(driver);
    Assert.assertEquals("Thank you for your order!", completePage.getConfirmationMessage());
    Assert.assertTrue(completePage.getDescriptionMessage().contains("Your order has been dispatched"));

    // Revenire acasă
    completePage.clickBackHome();
    Assert.assertTrue(driver.getCurrentUrl().contains("inventory")); // verificare că ești înapoi în catalog
}
}
