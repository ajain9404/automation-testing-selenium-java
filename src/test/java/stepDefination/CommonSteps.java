package stepDefination;

import org.openqa.selenium.WebDriver;


import hooks.Hooks;
import io.cucumber.java.en.When;
import pages.MainPage;

public class CommonSteps {

    WebDriver driver;
    MainPage mainPage;

    @When("user clicks on main menu")
    public void user_clicks_on_main_menu() {

        driver = Hooks.driver;              // get driver from Hooks
        mainPage = new MainPage(driver);    // initialize MainPage

        mainPage.mainMenu.click();          // click Main menu
    }
}

