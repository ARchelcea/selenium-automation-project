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

public class LoginWrongUser extends BaseTest {
	
	@Test @Ignore
	public void loginWithEmptyFields() {
	    driver.findElement(By.id("login-button")).click();

	    WebElement errorMessage = driver.findElement(By.xpath("//h3[@data-test='error']"));
	    String actualError = errorMessage.getText();

	    Assert.assertEquals("Epic sadface: Username is required", actualError);
	}

	@Test @Ignore
	public void loginWithInvalidCredentials() {
	    // Introducem date invalide
	    driver.findElement(By.id("user-name")).sendKeys("Robert");
	    driver.findElement(By.id("password")).sendKeys("Andrei");
	    driver.findElement(By.id("login-button")).click();

	    WebElement errorMessage = driver.findElement(By.xpath("//h3[@data-test='error']"));
	    String actualError = errorMessage.getText();

	    Assert.assertEquals("Epic sadface: Username and password do not match any user in this service", actualError);
	}
	
	  @Test
	  public void loginWithLockedOutUser() {
		    // Introducem username-ul blocat și parola corectă
		    driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		    driver.findElement(By.id("password")).sendKeys("secret_sauce");
		    driver.findElement(By.id("login-button")).click();

		    WebElement errorMessage = driver.findElement(By.xpath("//h3[@data-test='error']"));
		    String actualError = errorMessage.getText();

		    Assert.assertEquals("Epic sadface: Sorry, this user has been locked out.", actualError);
		}

}
