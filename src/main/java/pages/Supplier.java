package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Supplier {

   
    WebDriver driver;

    public Supplier(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//*[normalize-space()='Main']")
    public WebElement mainMenu;
    
    @FindBy(xpath = "//a[@href = 'supplier_dashboard.php']")
    public WebElement supplier_Link;
    
    @FindBy(name = "btn_new_party")
    public WebElement newSupplierBtn;
    
    @FindBy(name = "supplier_name")
    public WebElement supplier_name;
    
    @FindBy(name = "contact_no")
    public WebElement contactNumber;
    
    @FindBy(name = "address")
    public WebElement address;
    
    @FindBy(name = "account_no")
    public WebElement AccNumber;
    
    @FindBy(name = "bank_name")
    public WebElement bankName;
    
    @FindBy(xpath = "//button[@type = \'submit\']")
    public WebElement saveButton;
    
    
    

}
