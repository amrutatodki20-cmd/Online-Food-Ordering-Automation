package com.foodorder.tests;

import com.foodorder.base.BaseTest;
import com.foodorder.pages.CartPage;
import com.foodorder.pages.CheckoutPage;
import com.foodorder.pages.InventoryPage;
import com.foodorder.pages.LoginPage;
import com.foodorder.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {
    @Test(description = "Verify checkout completes and confirmation is displayed")
    public void completeCheckoutTest() {
        new LoginPage(getDriver()).open()
                .login(ConfigReader.get("username"), ConfigReader.get("password"));

        InventoryPage inventory = new InventoryPage(getDriver());
        Assert.assertTrue(inventory.isLoaded());
        inventory.addFirstProductToCart();
        inventory.openCart();

        CartPage cart = new CartPage(getDriver());
        Assert.assertTrue(cart.isLoaded());
        Assert.assertEquals(cart.getItemCount(), 1);
        cart.clickCheckout();

        CheckoutPage checkout = new CheckoutPage(getDriver());
        checkout.enterCustomerDetails();
        checkout.finishOrder();

        Assert.assertEquals(checkout.getConfirmationMessage(), "Thank you for your order!");
    }
}
