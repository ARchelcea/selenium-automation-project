package tests;

import base.BaseTest;

import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.json.JSONObject;
import utils.Reader;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test @Ignore
    public void loginWithValidUser() {

    	loginAndDismissAlert();

        // Assert pe elementul „Products”
        String productsTitle = driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/span")).getText();
        Assert.assertEquals("Products", productsTitle);
    }
    
    @Test @Ignore
    public void logoutWithValidUser() {
        
    	loginAndDismissAlert();

        // Click pe butonul de meniu
        WebElement menuButton = driver.findElement(By.id("react-burger-menu-btn"));
        menuButton.click();

        try {
            Thread.sleep(1000); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        WebElement logoutButton = driver.findElement(By.id("logout_sidebar_link"));
        logoutButton.click();

        WebElement loginButton = driver.findElement(By.id("login-button"));
        Assert.assertTrue(loginButton.isDisplayed());
    }

}
