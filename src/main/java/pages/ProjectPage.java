package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {
	WebDriver driver;
	
	public ProjectPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@href = 'project_dashboard.php']")
	public WebElement project_link;
	
	@FindBy(name = "btn_new_party")
	public WebElement addNewProj;

	@FindBy(name = "project_code")
	public WebElement projCode;
	
	@FindBy(name = "project_name")
	public WebElement projName;
	
	@FindBy(name = "remark")
	public WebElement remark;
	
	@FindBy(id = "budget_amount")
	public WebElement budgetAmt;
	
	@FindBy(xpath = "//button[contains(text(), 'SAVE')]")
	public WebElement saveBtn;
	
	

}
