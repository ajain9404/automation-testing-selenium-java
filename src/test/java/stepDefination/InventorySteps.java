package stepDefination;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;
import pages.InventoryPage;

public class InventorySteps {

    WebDriver driver;
    InventoryPage inventoryPage;

    @When("user navigates to supplier inventory")
    public void user_navigates_to_supplier_inventory() {

        driver = Hooks.driver;
        inventoryPage = new InventoryPage(driver);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(inventoryPage.inventoryLink));
        inventoryPage.inventoryLink.click();
    }

    @When("user clicks on Add New Item button")
    public void user_clicks_on_add_new_item_button() {
        inventoryPage.addNewItemBtn.click();
    }

    @When("user fills all item details")
    public void user_fills_all_item_details() {
        inventoryPage.itemName.sendKeys("SmartPhone");
        inventoryPage.quantity.sendKeys("10");
        inventoryPage.rate.sendKeys("500");
    }

    @When("user clicks on Add Item button")
    public void user_clicks_on_add_item_button() {
        inventoryPage.addItemBtn.click();
    }

    @Then("user verifies inventory is created successfully")
    public void user_verifies_inventory_is_created_successfully() {

        // 🔹 Manually open dashboard page
        driver.get("https://www.purnadata.in/PurnaDemo/purchase_item_dashboard.php");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // 🔹 Confirm correct page
        wait.until(ExpectedConditions.urlContains("purchase_item_dashboard.php"));

        Assert.assertTrue(
            driver.getCurrentUrl().contains("purchase_item_dashboard.php")
        );

        // 🔹 Wait until SmartPhone entry is visible
        wait.until(ExpectedConditions.visibilityOf(inventoryPage.smartPhone));

        // 🔹 Verify SmartPhone is visible
        Assert.assertTrue(
            inventoryPage.smartPhone.isDisplayed()
        );
    }

     }

