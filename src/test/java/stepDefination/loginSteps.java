package stepDefination;

import org.junit.Assert;

import org.openqa.selenium.WebDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
//import libraries.BaseClass;
import pages.LoginPage;
import hooks.Hooks;

public class loginSteps {
	public static WebDriver driver;
    LoginPage loginPage;


	@Given("user is on the login page")
	public void user_is_on_the_login_page() {
		driver = Hooks.driver;   // reuse same browser
        driver.get("https://www.purnadata.in/PurnaDemo/index.php");
        loginPage = new LoginPage(driver);

	     loginPage = new LoginPage(driver);
	     
//	     loginPage.login("admin", "admin");
	}
	
	
	@When("user enters valid username and password")
	public void user_enters_valid_username_and_password() {
	    loginPage.username.sendKeys("admin");
	    loginPage.password.sendKeys("admin");
	}
	
	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
	    loginPage.loginBtn.click();
	}
	
	@Then("user will be redirected to dashboard page")
	public void user_will_be_redirected_to_dashboard_page() {
		Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
	}




}
