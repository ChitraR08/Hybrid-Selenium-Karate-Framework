
package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import Base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;
import util.LoggerUtils;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePage() {
    	
    	LoggerUtils.info("Starting Home Page Test");

        HomePage homePage = new HomePage(driver);

        homePage.openHomePage();

        Assert.assertTrue(
            homePage.getPageTitle().contains("Automation Exercise")
        );

        Assert.assertTrue(homePage.isLogoDisplayed());

        System.out.println("Home page title and logo verified!");
        
        LoggerUtils.info("Home Page opened successfully");
    }

    @Test
    public void verifyProductsNavigation() {

        HomePage homePage = new HomePage(driver);

        homePage.openHomePage();
        homePage.clickProducts();

        Assert.assertTrue(
        	    driver.getCurrentUrl().contains("products"),
        	    "Products page navigation failed. Current URL: "
        	    + driver.getCurrentUrl());
        System.out.println("Products navigation verified!");
    }
    

@Test
public void verifyProductSearch() {

    HomePage homePage = new HomePage(driver);
    ProductsPage productsPage = new ProductsPage(driver);

    homePage.openHomePage();
    homePage.clickProducts();

    productsPage.searchProduct("Blue Top");

    int count = productsPage.getProductCount();

    Assert.assertTrue(count > 0,
            "No products found for the search!");

    System.out.println("Product search passed. Results: " + count);
}

@Test
public void verifyAddProductToCart() {

    HomePage homePage = new HomePage(driver);
    ProductsPage productsPage = new ProductsPage(driver);

    homePage.openHomePage();
    homePage.clickProducts();

    productsPage.searchProduct("Blue Top");

    productsPage.addFirstProductToCart();

    Assert.assertTrue(
        productsPage.isProductDisplayedInCart("Blue Top"),
        "Blue Top was not found in the cart!"
    );

    System.out.println("Add to Cart test passed!");
}

@Test
public void verifyRemoveProductFromCart() {

    HomePage homePage = new HomePage(driver);
    ProductsPage productsPage = new ProductsPage(driver);

    homePage.openHomePage();
    homePage.clickProducts();

    productsPage.searchProduct("Blue Top");
    productsPage.addFirstProductToCart();

    productsPage.removeProductFromCart();

    Assert.assertTrue(
        productsPage.isCartEmpty(),
        "Cart is not empty after removing product!"
    );

    System.out.println("Remove Product test passed!");
}
}
