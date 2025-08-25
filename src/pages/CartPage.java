package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private WebDriver driver;

    private By removeButton = By.id("remove-sauce-labs-backpack");
    private By cartItem = By.className("cart_item");
    private By pageTitle = By.xpath("//*[@id=\"header_container\"]/div[2]/span");
    private By continueShoppingButton = By.id("continue-shopping");
    private By checkoutButton = By.id("checkout");
    private By itemName = By.className("inventory_item_name");
    private By itemPrice = By.className("inventory_item_price");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isProductInCart() {
        return driver.findElements(cartItem).size() > 0;
    }

    public void removeProduct() {
        driver.findElement(removeButton).click();
    }

    public String getPageTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingButton).click();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    public String getItemName() {
        return driver.findElement(itemName).getText();
    }

    public String getItemPrice() {
        return driver.findElement(itemPrice).getText();
    }

    public boolean isCartEmpty() {
        return driver.findElements(cartItem).size() == 0;
    }
}
