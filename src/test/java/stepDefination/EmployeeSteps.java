package stepDefination;

import java.time.Duration;


import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import hooks.Hooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.EmployeePage;

public class EmployeeSteps {
	WebDriver driver;
	EmployeePage empPage;
	
	

	@When("user clicks on employee link")
	public void user_clicks_on_employee_link() {
		driver = Hooks.driver;
		empPage = new EmployeePage(driver);
		
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		  wait.until(ExpectedConditions.elementToBeClickable(empPage.employee_Link))
		        .click();
	   
	}
	
	@When("user clicks on add new employee button")
	public void user_clicks_on_add_new_employee_button() {
	    
		empPage.addNewEmp.click();
	}
	
	@When("user fills the employee details")
	public void user_fills_the_employee_details() {
		
		empPage.empName.sendKeys("Vikas Khanna");
		empPage.empDept.sendKeys("HR");
		empPage.empEmail.sendKeys("vikaskhanna@hcl.com");
		empPage.empMob.sendKeys("9876543210");
		empPage.empCityComp.sendKeys("3500");
		empPage.empPFTax.sendKeys("5000");
		empPage.empNetAmt.sendKeys("65000");

	}
	
	@When("user clicks on calculate button")
	public void user_clicks_on_calculate_button() {
	    empPage.calculate.click();
	    empPage.saveButton.click();
	}
	
	@Then("user verifies employee data is added successfully")
	public void user_verifies_employee_data_is_added_successfully() {
	   Alert alert = driver.switchTo().alert();
	   String alertText = alert.getText();
	   Assert.assertTrue(alertText.contains("Are you sure you want to Employee Details"));
	   alert.accept();
	   
	}




}
