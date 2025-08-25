package tests;

import base.BaseTest;
import org.json.JSONObject;
import org.junit.Assert;
import org.junit.Ignore;
import org.junit.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.Reader;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FilterProducts extends BaseTest {

    @Test @Ignore
    public void filterByNameAToZ() {
    	loginAndDismissAlert();

        ProductsPage productsPage = new ProductsPage(driver);//selectam pagina de produse
        productsPage.selectSortOption("Name (A to Z)");//selectam opțiunea "Name (A to Z)"

        List<String> actualProductNames = productsPage.getProductNames();//luam lista de produse si o sortam
        List<String> expectedProductNames = new ArrayList<>(actualProductNames);
        Collections.sort(expectedProductNames);

        Assert.assertEquals(expectedProductNames, actualProductNames); //check daca lista e sortata corect
    }
    
    @Test @Ignore
    public void filterByNameZToA() {
    	loginAndDismissAlert();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.selectSortOption("Name (Z to A)");

        List<String> actualProductNames = productsPage.getProductNames();
        List<String> expectedProductNames = new ArrayList<>(actualProductNames);
        Collections.sort(expectedProductNames, Collections.reverseOrder());

        Assert.assertEquals(expectedProductNames, actualProductNames);
    }
    
    @Test @Ignore
    public void filterByPriceLowToHigh() {
    	loginAndDismissAlert();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.selectSortOption("Price (low to high)");

        List<Double> actualPrices = productsPage.getProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        Assert.assertEquals(expectedPrices, actualPrices);
    }
    
    @Test
    public void filterByPriceHighToLow() {
    	loginAndDismissAlert();

        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.selectSortOption("Price (high to low)");

        List<Double> actualPrices = productsPage.getProductPrices();
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices, Collections.reverseOrder());

        Assert.assertEquals(expectedPrices, actualPrices);
    }



}
