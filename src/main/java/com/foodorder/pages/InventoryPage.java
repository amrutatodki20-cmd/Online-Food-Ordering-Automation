package com.foodorder.pages;

import com.foodorder.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By pageTitle = By.cssSelector(".title");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getInt("explicitWaitSeconds")));
    }

    public boolean isLoaded() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle))
                .getText().equalsIgnoreCase("Products");
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-test^='add-to-cart']"))).click();
    }

    public void removeFirstProductFromCart() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-test^='remove']"))).click();
    }

    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void openCart() {
        driver.findElement(cartLink).click();
    }
}
