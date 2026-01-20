package stepDefination;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.time.Duration;
import pages.ProjectPage;

public class ProjectSteps {

    WebDriver driver;
    ProjectPage projPage;
    WebDriverWait wait;

    @When("user navigates to project link")
    public void user_navigates_to_project_link() {

        driver = Hooks.driver;
        projPage = new ProjectPage(driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ✅ Wait and click project link
        wait.until(ExpectedConditions.elementToBeClickable(projPage.project_link))
            .click();
    }

    @When("user clicks on add new project")
    public void user_clicks_on_add_new_project() {

        // ✅ Wait for Add New Project button and click
        wait.until(ExpectedConditions.elementToBeClickable(projPage.addNewProj))
            .click();

        // ✅ Ensure navigation to project form page
        wait.until(ExpectedConditions.visibilityOf(projPage.projName));
    }

    @When("user fills the project details")
    public void user_fills_the_project_details() {

        // ✅ Wait for each field before interacting
        wait.until(ExpectedConditions.visibilityOf(projPage.projName))
            .sendKeys("Purna Automation");

        wait.until(ExpectedConditions.visibilityOf(projPage.projCode))
            .sendKeys("AGFD091");

        wait.until(ExpectedConditions.visibilityOf(projPage.budgetAmt))
            .sendKeys("4500");

        wait.until(ExpectedConditions.visibilityOf(projPage.remark))
            .sendKeys("Cucumber BDD Framework working well");
    }

    @When("user clicks on save button")
    public void user_clicks_on_save_button() {

        // ✅ Wait for Save button and click
        wait.until(ExpectedConditions.elementToBeClickable(projPage.saveBtn))
            .click();
    }

    @Then("project details are added successfully")
    public void project_details_are_added_successfully() {

        // ✅ Wait for alert to appear
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);

        Assert.assertTrue(
            alertText.contains("Are you sure you want to Save Project")
        );

        alert.accept();
    }
}
