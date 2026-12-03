package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isOpen() {
        return driver.getCurrentUrl().contains("inventory.html")
                && !driver.findElements(By.className("inventory_item_name")).isEmpty();
    }

    public void addBackpack() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
    }

    public String cartCount() {
        return driver.findElement(By.className("shopping_cart_badge")).getText();
    }

    public void openCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }
}
