package ui.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ui.pages.CartPage;
import ui.pages.InventoryPage;
import ui.pages.LoginPage;

import java.util.Arrays;
import java.util.List;

import static utils.Constants.*;
import static utils.TestUtils.getRandomItems;

public class ShoppingCartTest extends BaseUITest {

    private WebDriver driver;

    @BeforeTest
    public void openLoginPage(){
        driver = super.driver;
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
        loginPage.login(STANDARD_USER, STANDARD_PASSWORD);
    }

    @Test
    public void shouldAddItemsInShoppingCart(){
        InventoryPage inventoryPage = new InventoryPage(driver);
        List<String> availableItems = inventoryPage.getAllPositionNames();
        List<String> itemsToAdd = getRandomItems(availableItems);
        inventoryPage.addMultipleProductsToCart(itemsToAdd);
        Assert.assertEquals(inventoryPage.getCartItemCount(), AMOUNT_OF_ITEMS, "Cart should contain correct number of items");
    }

    @Test
    public void shouldRemoveItemsInShoppingCart(){
        InventoryPage inventoryPage = new InventoryPage(driver);
        List<String> availableItems = inventoryPage.getAllPositionNames();
        List<String> itemsToAdd = getRandomItems(availableItems);
        inventoryPage.addMultipleProductsToCart(itemsToAdd);
        inventoryPage.removeProductFromCart(itemsToAdd.get(1));
        Assert.assertEquals(inventoryPage.getCartItemCount(), AMOUNT_OF_ITEMS-1, "Cart should contain correct number of items");
    }

    @Test
    public void shouldCalculateItems() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        List<String> productsToAdd = Arrays.asList("Sauce Labs Backpack", "Sauce Labs Bike Light");
        inventoryPage.addMultipleProductsToCart(productsToAdd);
        inventoryPage.goToCart();
        CartPage cartPage = new CartPage(driver);
        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page should be displayed");
        int numberOfItems = cartPage.getNumberOfItemsInCart();
        Assert.assertEquals(numberOfItems, productsToAdd.size(),
                "Cart should contain correct number of items");
        double totalPrice = cartPage.getTotalPrice();
        Assert.assertTrue(totalPrice > 0, "Total price should be greater than 0");
    }

}
