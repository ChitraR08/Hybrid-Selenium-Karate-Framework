
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import util.WaitUtils;

public class HomePage {

    WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By logo = By.cssSelector(".logo");
    By productsLink = By.xpath("//a[contains(@href,'/products')]");

    // Actions
    public void openHomePage() {
        driver.get("https://automationexercise.com");
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isLogoDisplayed() {
        return driver.findElement(logo).isDisplayed();
    }

    public void clickProducts() {

        WaitUtils waitUtils = new WaitUtils(driver);

        // Wait for Products link
        WebElement products =
                waitUtils.waitForClickability(productsLink);

        // Click Products
        products.click();

        // Wait until Products page URL is loaded
        new org.openqa.selenium.support.ui.WebDriverWait(
                driver, java.time.Duration.ofSeconds(15))
                .until(
                    org.openqa.selenium.support.ui.ExpectedConditions
                            .urlContains("/products")
                );
    }
}
