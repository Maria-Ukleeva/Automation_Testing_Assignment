package ui.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name")
    private WebElement firstNameInput;

    @FindBy(id = "last-name")
    private WebElement lastNameInput;

    @FindBy(id = "postal-code")
    private WebElement postalCodeInput;

    @FindBy(id = "continue")
    private WebElement continueButton;

    @FindBy(id = "finish")
    private WebElement finishButton;

    @FindBy(className = "complete-header")
    private WebElement confirmationMessage;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    @FindBy(css = ".summary_subtotal_label")
    private WebElement subtotalLabel;

    @FindBy(css = ".summary_tax_label")
    private WebElement taxLabel;

    @FindBy(css = ".summary_total_label")
    private WebElement totalLabel;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(postalCodeInput, postalCode);
        click(continueButton);
    }

    public void fillCheckoutInformation(String lastName, String postalCode) {
        sendKeys(lastNameInput, lastName);
        sendKeys(postalCodeInput, postalCode);
        click(continueButton);
    }

    public void completePurchase() {
        click(finishButton);
    }

    public String getConfirmationMessage() {
        waitForElementToBeVisible(confirmationMessage);
        return confirmationMessage.getText();
    }

    public String getErrorMessage() {
        waitForElementToBeVisible(errorMessage);
        return errorMessage.getText();
    }

    public double getSubtotal() {
        String subtotalText = subtotalLabel.getText().replace("Item total: $", "");
        return Double.parseDouble(subtotalText);
    }

    public double getTax() {
        String taxText = taxLabel.getText().replace("Tax: $", "");
        return Double.parseDouble(taxText);
    }

    public double getTotal() {
        String totalText = totalLabel.getText().replace("Total: $", "");
        return Double.parseDouble(totalText);
    }

    public boolean isCheckoutComplete() {
        return confirmationMessage.isDisplayed();
    }

}