package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//*[normalize-space()='Main']")
    public WebElement mainMenu;

    @FindBy(xpath = "//a[@href = 'purchase_item_dashboard.php']")
    public WebElement inventoryLink;

    @FindBy(xpath = "//button[contains(text(),'Add New Item')]")
    public WebElement addNewItemBtn;

    @FindBy(name = "itemcode")
    public WebElement itemCode;

    @FindBy(name = "itemname")
    public WebElement itemName;

    @FindBy(name = "units")
    public WebElement unit;

    @FindBy(name = "quantity")
    public WebElement quantity;

    @FindBy(name = "rate")
    public WebElement rate;
  
    @FindBy(xpath = "//button[contains(text(),'ADD ITEM')]")
    public WebElement addItemBtn;

    public void clickAddNewItem() {
        addNewItemBtn.click();
    }
    
    @FindBy(xpath = "//td[contains(text(), 'SmartPhone')]")
    public WebElement smartPhone;
    

}
