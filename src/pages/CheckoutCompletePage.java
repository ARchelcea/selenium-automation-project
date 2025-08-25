package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage {
    private WebDriver driver;

    private By confirmationMessage = By.className("complete-header");
    private By descriptionMessage = By.className("complete-text");
    private By backHomeButton = By.id("back-to-products");

    public CheckoutCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }

    public String getDescriptionMessage() {
        return driver.findElement(descriptionMessage).getText();
    }

    public void clickBackHome() {
        driver.findElement(backHomeButton).click();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
