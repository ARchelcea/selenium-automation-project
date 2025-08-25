package pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class ProductsPage {
    private WebDriver driver;

    private By firstProductAddToCart = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");
    private By firstProductTitle = By.xpath("(//div[@class='inventory_item_name'])[1]");
    private By sortDropdown = By.xpath("//select[@class='product_sort_container']");
    private By productNameElements = By.xpath("//div[@class='inventory_item_name']");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void addFirstProductToCart() {
        driver.findElement(firstProductAddToCart).click();
    }

    public void openCart() {
        driver.findElement(cartIcon).click();
    }
    
    public void openFirstProductDetails() {
        driver.findElement(firstProductTitle).click();
    }
    
    public void selectSortOption(String optionText) {
        Select dropdown = new Select(driver.findElement(sortDropdown));
        dropdown.selectByVisibleText(optionText);
    }

    public List<String> getProductNames() {
        List<WebElement> elements = driver.findElements(productNameElements);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {  //for-each parcurge fiecare element din lista si
            names.add(el.getText());  //luam numele produsului
        }
        return names;
    }
    
    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        List<WebElement> priceElements = driver.findElements(By.className("inventory_item_price")); //gasim elementele cu pret
        for (WebElement element : priceElements) {             //scoatem $ si spatii libere
            String priceText = element.getText().replace("$", "").trim();
            prices.add(Double.parseDouble(priceText));         //returnam lista cu preturi
        }
        return prices;
    }


    
}
