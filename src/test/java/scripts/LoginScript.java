package scripts;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import support.Config;
import support.UiTestBase;

public class LoginScript extends UiTestBase {

    @Test
    public void validUserOpensInventory() {
        new LoginPage(driver).login(Config.get("validUser"), Config.get("validPassword"));
        Assert.assertTrue(new InventoryPage(driver).isOpen(),
                "TC-LOGIN-01: inventory should open for standard_user");
    }

    @Test
    public void lockedUserIsRejected() {
        LoginPage login = new LoginPage(driver);
        login.login(Config.get("lockedUser"), Config.get("validPassword"));
        Assert.assertTrue(login.errorText().toLowerCase().contains("locked out"),
                "TC-LOGIN-02: locked user should see a locked-out error");
    }

    @Test
    public void blankPasswordIsRejected() {
        LoginPage login = new LoginPage(driver);
        login.login(Config.get("validUser"), "");
        Assert.assertTrue(login.errorText().toLowerCase().contains("password is required"),
                "TC-LOGIN-03: empty password should be rejected");
    }
}
