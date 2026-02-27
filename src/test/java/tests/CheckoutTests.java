package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class CheckoutTests extends BaseTest {

    private void loginAddOneItemAndGoToCheckoutInfo() {
        LoginPage lp = new LoginPage(driver);
        lp.open(BASE_URL);
        lp.login(VALID_USER, VALID_PASS);

        InventoryPage inv = new InventoryPage(driver);
        Assert.assertTrue(inv.isAt(), "Expected inventory page");

        inv.addToCartByProductName("Sauce Labs Backpack");
        inv.openCart();

        CartPage cart = new CartPage(driver);
        cart.checkout();
    }

    @Test
    public void CO_001_checkoutCompleteHappyPath() {
        loginAddOneItemAndGoToCheckoutInfo();

        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        Assert.assertTrue(info.getTitle().toLowerCase().contains("checkout"), "Expected checkout info page");

        info.fill("Irpan", "Fajar", "12345");
        info.continueNext();

        CheckoutOverviewPage ov = new CheckoutOverviewPage(driver);
        Assert.assertTrue(ov.getTitle().toLowerCase().contains("overview"), "Expected checkout overview page");

        ov.finish();

        CheckoutCompletePage done = new CheckoutCompletePage(driver);
        Assert.assertTrue(done.getTitle().toLowerCase().contains("complete"), "Expected checkout complete page");
        Assert.assertTrue(done.getCompleteHeader().toLowerCase().contains("thank"), "Expected thank you message");
    }

    // Mandatory rules (these are enforced by SauceDemo)
    @Test
    public void BR_001_firstNameMandatory() {
        loginAddOneItemAndGoToCheckoutInfo();

        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        info.fill("", "Fajar", "12345");
        info.continueNext();

        Assert.assertTrue(info.getError().toLowerCase().contains("first name"), "Expected first name required error");
    }

    @Test
    public void BR_002_lastNameMandatory() {
        loginAddOneItemAndGoToCheckoutInfo();

        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        info.fill("Irpan", "", "12345");
        info.continueNext();

        Assert.assertTrue(info.getError().toLowerCase().contains("last name"), "Expected last name required error");
    }

    @Test
    public void BR_003_postalCodeMandatory() {
        loginAddOneItemAndGoToCheckoutInfo();

        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        info.fill("Irpan", "Fajar", "");
        info.continueNext();

        Assert.assertTrue(info.getError().toLowerCase().contains("postal"), "Expected postal code required error");
    }

    // Business rules from assessment (may reveal gaps in SauceDemo validation)
    @Test
    public void BR_004_firstNameAlphabetOnlyMax50() {
        loginAddOneItemAndGoToCheckoutInfo();

        // invalid: contains digits + length > 50
        String invalid = "Irpan1234567890_ABCDEFGHIJKLMNOPQRSTUVWXYZ_ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        info.fill(invalid, "Fajar", "12345");
        info.continueNext();

        // Expected per requirement: validation error. If the app allows it, this test will fail and be recorded as a defect.
        Assert.assertTrue(info.getError().length() > 0, "Expected validation error for invalid First Name (alphabet only, max 50)");
    }

    @Test
    public void BR_005_lastNameAlphabetOnlyMax50() {
        loginAddOneItemAndGoToCheckoutInfo();

        String invalid = "Fajar1234567890_ABCDEFGHIJKLMNOPQRSTUVWXYZ_ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        info.fill("Irpan", invalid, "12345");
        info.continueNext();

        Assert.assertTrue(info.getError().length() > 0, "Expected validation error for invalid Last Name (alphabet only, max 50)");
    }

    @Test
    public void BR_006_postalCodeNumericMax10() {
        loginAddOneItemAndGoToCheckoutInfo();

        // invalid: alphanumeric + length 11
        CheckoutInfoPage info = new CheckoutInfoPage(driver);
        info.fill("Irpan", "Fajar", "12AB34567890");
        info.continueNext();

        Assert.assertTrue(info.getError().length() > 0, "Expected validation error for Postal Code (numeric, max 10)");
    }
}
