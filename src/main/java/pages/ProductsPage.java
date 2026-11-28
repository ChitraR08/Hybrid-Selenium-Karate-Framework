
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import util.WaitUtils;

public class ProductsPage {

    WebDriver driver;

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By searchBox = By.id("search_product");
    By searchButton = By.id("submit_search");
    By productResults = By.xpath("//div[@class='productinfo text-center']");

    By addToCartButton =
    	    By.xpath("(//a[contains(@class,'add-to-cart')])[1]");

    	By cartModal = By.id("cartModal");

    	By viewCartLink =
    	    By.xpath("//div[@id='cartModal']//a[contains(@href,'view_cart')]");
    	
    	By removeProductButton =
    		    By.xpath("//a[@class='cart_quantity_delete']");

    		By cartTable =
    		    By.id("cart_info");	
    // Actions

    		public void searchProduct(String productName) {

    		    WaitUtils waitUtils = new WaitUtils(driver);

    		    // Enter product name
    		    waitUtils.waitForVisibility(searchBox).sendKeys(productName);

    		    // Scroll Search button into the center of the screen
    		    org.openqa.selenium.WebElement search =
    		            waitUtils.waitForVisibility(searchButton);

    		    ((org.openqa.selenium.JavascriptExecutor) driver)
    		            .executeScript(
    		                    "arguments[0].scrollIntoView({block: 'center'});",
    		                    search
    		            );

    		    // Hide Google advertisement iframes covering the button
    		    ((org.openqa.selenium.JavascriptExecutor) driver)
    		            .executeScript(
    		                    "document.querySelectorAll(\"iframe[id^='aswift'], iframe[id^='google_ads']\")"
    		                    + ".forEach(frame => frame.style.setProperty('display', 'none', 'important'));"
    		            );

    		    // Click Search using Selenium
    		    waitUtils.waitForClickability(searchButton).click();
    		}
public void addFirstProductToCart() {

    WaitUtils waitUtils = new WaitUtils(driver);

    WebElement button =
            waitUtils.waitForVisibility(addToCartButton);

    // Scroll Add to Cart button into view
    ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});",
                    button
            );

    // Hide Google advertisement iframe
    ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript(
                    "document.querySelectorAll(\"iframe[id^='aswift']\")"
                    + ".forEach(frame => frame.style.setProperty("
                    + "'display', 'none', 'important'));"
            );

    // Perform normal Selenium click
    waitUtils.waitForClickability(addToCartButton).click();

    // Wait for cart modal
    waitUtils.waitForVisibility(cartModal);

    // Click View Cart
    waitUtils.waitForClickability(viewCartLink).click();
}

	public boolean isProductDisplayedInCart(String productName) {

        By productInCart = By.xpath(
            "//td[@class='cart_description']//a[text()='"
            + productName + "']"
        );

        return new WaitUtils(driver)
                .waitForVisibility(productInCart)
                .isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(productResults).size();
    }
    
 // Remove product from cart
    public void removeProductFromCart() {

        WaitUtils waitUtils = new WaitUtils(driver);

        waitUtils.waitForClickability(removeProductButton).click();
    }

    // Verify product is removed
    public boolean isCartEmpty() {

        By emptyCartMessage =
            By.xpath("//b[text()='Cart is empty!']");

        return new WaitUtils(driver)
                .waitForVisibility(emptyCartMessage)
                .isDisplayed();
    }
}
