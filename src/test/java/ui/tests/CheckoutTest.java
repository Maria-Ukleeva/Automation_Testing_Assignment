package ui.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ui.pages.*;
import static utils.Constants.STANDARD_PASSWORD;
import static utils.Constants.STANDARD_USER;
import utils.Constants;

import java.util.Arrays;
import java.util.List;

public class CheckoutTest extends BaseUITest {

    private WebDriver driver;

    @BeforeTest
    public void openLoginPage(){
        driver = super.driver;
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.login(STANDARD_USER, STANDARD_PASSWORD);
    }

    @Test
    public void shouldCompleteCheckoutProcess() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        List<String> productsToAdd = Arrays.asList("Sauce Labs Backpack", "Sauce Labs Bike Light");
        inventoryPage.addMultipleProductsToCart(productsToAdd);
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCheckoutInformation(Constants.FIRST_NAME, Constants.LAST_NAME, Constants.POSTAL_CODE);
        double subtotal = checkoutPage.getSubtotal();
        double tax = checkoutPage.getTax();
        double total = checkoutPage.getTotal();
        Assert.assertTrue(subtotal > 0, "Subtotal should be greater than 0");
        Assert.assertTrue(tax > 0, "Tax should be greater than 0");
        Assert.assertEquals(total, subtotal + tax, 0.01,
                "Total should equal subtotal plus tax");
        checkoutPage.completePurchase();
        Assert.assertTrue(checkoutPage.isCheckoutComplete());
        String confirmationMessage = checkoutPage.getConfirmationMessage();
        Assert.assertTrue(confirmationMessage.contains("Thank you for your order!"),
                "Order confirmation message should be displayed");
    }

    @Test
    public void shouldNotCompleteCheckoutProcessWithoutInformation() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        List<String> productsToAdd = Arrays.asList("Sauce Labs Backpack", "Sauce Labs Bike Light");
        inventoryPage.addMultipleProductsToCart(productsToAdd);
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        cartPage.proceedToCheckout();
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.fillCheckoutInformation(Constants.LAST_NAME, Constants.POSTAL_CODE);
        String errorMessage = checkoutPage.getErrorMessage();
        System.out.println(errorMessage);
        Assert.assertTrue(errorMessage.contains("First Name is required"),
                "Error message should be displayed");
    }
}
