package hooks;

import io.cucumber.java.After;

import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;

public class Hooks {

    public static WebDriver driver;

    //  browser must start
    @Before(order = 0)
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    // Common login (works for ALL sections)
    @Before(order = 1)
    public void login() {
        driver.get("https://www.purnadata.in/PurnaDemo/index.php");
        LoginPage loginPage = new LoginPage(driver);
        loginPage.username.sendKeys("admin");
        loginPage.password.sendKeys("admin");
        loginPage.loginBtn.click();
    }

    @After(order = 100)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
