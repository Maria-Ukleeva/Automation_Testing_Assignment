package ui.tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import ui.pages.InventoryPage;
import ui.pages.LoginPage;

import static utils.Constants.*;

public class LoginTest extends BaseUITest {

    private WebDriver driver;

    @BeforeTest
    public void openLoginPage(){
        driver = super.driver;
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openLoginPage();
    }


    @Test
    public void shouldSuccessfulLogin(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(STANDARD_USER, STANDARD_PASSWORD);
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(inventoryPage.isInventoryPageDisplayed(), "User should be redirected to products page after successful login");
    }

    @Test
    public void shouldNotLoginWithWrongCredentials(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(STANDARD_USER, STANDARD_PASSWORD+"1");
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Username and password do not match any user in this service", "Error message should be displayed for invalid credentials");
    }
    @Test
    public void shouldNotLoginWithLockedUser(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(LOCKED_USER, STANDARD_PASSWORD);
        Assert.assertTrue(loginPage.isLoginPageDisplayed());
        Assert.assertEquals(loginPage.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.", "Error message should be displayed for locked user");
    }
}
