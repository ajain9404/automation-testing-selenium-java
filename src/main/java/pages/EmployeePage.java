package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeePage {
	WebDriver driver;
	
	public EmployeePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	@FindBy(xpath = "//span[contains(text(), 'Main')]")
	public WebElement mainmenu;
	
	@FindBy(xpath = "//a[@href = 'employee_dashboard.php']")
	public WebElement employee_Link;
	
	@FindBy(xpath = "//button[contains(text(), 'Add New Employee')]")
	public WebElement addNewEmp;
	
	@FindBy(name = "name")
	public WebElement empName;
	
	@FindBy(name = "department")
	public WebElement empDept;
	
	@FindBy(name = "mobile")
	public WebElement empMob;
	
	@FindBy(name = "email")
	public WebElement empEmail;
	
	@FindBy(name = "city_compo")
	public WebElement empCityComp;
	
	@FindBy(name = "pf_tax")
	public WebElement empPFTax;
	
	@FindBy(name = "net_amount")
	public WebElement empNetAmt;
	
	@FindBy(id = "myButton")
	public WebElement calculate;
	
	@FindBy(xpath = "//button[contains(text(), 'SAVE')]")
	public WebElement saveButton;
}
