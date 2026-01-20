package stepDefination;

import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.Supplier;

public class SupplierSteps {

    WebDriver driver;
    Supplier supplierPage;
    WebDriverWait wait;

    @When("user navigates to supplier")
    public void user_navigates_to_supplier() {
        driver = Hooks.driver;
        supplierPage = new Supplier(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        wait.until(ExpectedConditions.elementToBeClickable(supplierPage.supplier_Link));
        supplierPage.supplier_Link.click();
    }

    @When("user clicks on New Supplier button")
    public void user_clicks_on_new_supplier_button() {
        wait.until(ExpectedConditions.elementToBeClickable(supplierPage.newSupplierBtn));
        supplierPage.newSupplierBtn.click();
    }

    @When("user fills supplier details")
    public void user_fills_supplier_details() {

        wait.until(ExpectedConditions.visibilityOf(supplierPage.address));
        supplierPage.address.sendKeys("Nagpur, Maharashtra");

        wait.until(ExpectedConditions.visibilityOf(supplierPage.AccNumber));
        supplierPage.AccNumber.sendKeys("789012");

        wait.until(ExpectedConditions.visibilityOf(supplierPage.bankName));
        supplierPage.bankName.sendKeys("HDFC");

        wait.until(ExpectedConditions.visibilityOf(supplierPage.contactNumber));
        supplierPage.contactNumber.sendKeys("9876543210");

        wait.until(ExpectedConditions.visibilityOf(supplierPage.supplier_name));
        supplierPage.supplier_name.sendKeys("Adiva");
    }

    @When("user clicks on Save button")
    public void user_clicks_on_save_button() {
        wait.until(ExpectedConditions.elementToBeClickable(supplierPage.saveButton));
        supplierPage.saveButton.click();
    }

    @Then("user verifies Supplier is created successfully")
    public void user_verifies_supplier_is_created_successfully() {

        // Wait for confirmation alert
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();
        Assert.assertTrue(alertText.contains("Are you sure you want to save"));

        alert.accept();
    }
}
