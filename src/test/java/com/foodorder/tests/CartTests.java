package com.foodorder.tests;

import com.foodorder.base.BaseTest;
import com.foodorder.pages.CartPage;
import com.foodorder.pages.InventoryPage;
import com.foodorder.pages.LoginPage;
import com.foodorder.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTests extends BaseTest {
    private InventoryPage loginAndOpenInventory() {
        new LoginPage(getDriver()).open()
                .login(ConfigReader.get("username"), ConfigReader.get("password"));
        InventoryPage inventory = new InventoryPage(getDriver());
        Assert.assertTrue(inventory.isLoaded());
        return inventory;
    }

    @Test(description = "Verify a product can be added to the cart")
    public void addProductToCartTest() {
        InventoryPage inventory = loginAndOpenInventory();
        inventory.addFirstProductToCart();
        Assert.assertEquals(inventory.getCartCount(), "1");
    }

    @Test(description = "Verify a product can be removed from the cart")
    public void removeProductFromCartTest() {
        InventoryPage inventory = loginAndOpenInventory();
        inventory.addFirstProductToCart();
        inventory.removeFirstProductFromCart();
        Assert.assertFalse(getDriver().getPageSource().contains("shopping_cart_badge"),
                "Cart badge should disappear when the cart is empty");
    }

    @Test(description = "Verify cart page displays the added item")
    public void cartDisplaysAddedItemTest() {
        InventoryPage inventory = loginAndOpenInventory();
        inventory.addFirstProductToCart();
        inventory.openCart();

        CartPage cart = new CartPage(getDriver());
        Assert.assertTrue(cart.isLoaded());
        Assert.assertEquals(cart.getItemCount(), 1);
    }
}
