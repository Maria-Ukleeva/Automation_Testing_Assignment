package ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(css = ".inventory_item_price")
    private List<WebElement> itemPrices;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public int getNumberOfItemsInCart() {
        return cartItems.size();
    }

    public double getTotalPrice() {
        double total = 0.0;
        for (WebElement priceElement : itemPrices) {
            String priceText = priceElement.getText().replace("$", "");
            total += Double.parseDouble(priceText);
        }
        return total;
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }

    public boolean isCartPageDisplayed() {
        return checkoutButton.isDisplayed();
    }
}