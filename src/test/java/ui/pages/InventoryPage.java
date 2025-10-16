package ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;


public class InventoryPage extends BasePage {


    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(className = "inventory_item_name")
    private List<WebElement> productItemNames;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(id = "react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id = "logout_sidebar_link")
    private WebElement logoutLink;


    public InventoryPage (WebDriver driver){
        super(driver);
    }

    public void addProductToCart(String productName) {
        WebElement product = findProductByName(productName);
        if (product != null) {
            WebElement addToCartButton = product.findElement(By.xpath("//div[contains(text(), '"+productName+"')]/ancestor::div[@class='inventory_item']//button[contains(@class, 'btn_inventory')]"));
            click(addToCartButton);
        }
    }

    public void removeProductFromCart(String productName) {
        WebElement product = findProductByName(productName);
        if (product != null) {
            WebElement addToCartButton = product.findElement(By.xpath("//div[contains(text(), '"+productName+"')]/ancestor::div[@class='inventory_item']//button[contains(@class, 'btn_inventory')]"));
            click(addToCartButton);
        }
    }

    public void addMultipleProductsToCart(List<String> productNames) {
        for (String productName : productNames) {
            addProductToCart(productName);
        }
    }

    public List<String> getAllPositionNames(){
        List<String> itemsListNames = new ArrayList<>();
        for (WebElement item : productItemNames){
            itemsListNames.add(item.getText());
        }
        return itemsListNames;
    }
    public int getCartItemCount() {
        driver.navigate().refresh();
        String countText = cartIcon.getText();
        return countText.isEmpty() ? 0 : Integer.parseInt(countText);
    }

    public void goToCart() {
        click(cartIcon);
    }
    public void logout() {
        click(menuButton);
        waitForElementToBeClickable(logoutLink);
        click(logoutLink);
    }
    private WebElement findProductByName(String productName) {
        for (WebElement product : productItems) {
            WebElement titleElement = product.findElement(org.openqa.selenium.By.cssSelector(".inventory_item_name"));
            if (titleElement.getText().equals(productName)) {
                return product;
            }
        }
        return null;
    }

    public boolean isInventoryPageDisplayed() {
        return cartIcon.isDisplayed() && !productItems.isEmpty();
    }
}
