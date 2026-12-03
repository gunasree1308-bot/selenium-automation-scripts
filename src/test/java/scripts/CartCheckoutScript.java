package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;
import support.Config;
import support.UiTestBase;

public class CartCheckoutScript extends UiTestBase {

    @Test
    public void addingBackpackSetsCartCount() {
        new LoginPage(driver).login(Config.get("validUser"), Config.get("validPassword"));
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addBackpack();
        Assert.assertEquals(inventory.cartCount(), "1",
                "TC-INV-03: cart badge should show 1 after adding the backpack");
    }

    @Test
    public void checkoutShowsThankYou() {
        new LoginPage(driver).login(Config.get("validUser"), Config.get("validPassword"));
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addBackpack();
        inventory.openCart();
        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.placeOrder(
                Config.get("checkoutFirst"),
                Config.get("checkoutLast"),
                Config.get("checkoutPostal"));
        Assert.assertTrue(checkout.confirmation().toLowerCase().contains("thank you"),
                "TC-CO-01: checkout should end on the thank-you heading");
    }
}
