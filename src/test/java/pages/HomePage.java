package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    // Locators
    @FindBy(id = "twotabsearchtextbox")
    private WebElement searchBox;

    @FindBy(id = "nav-search-submit-button")
    private WebElement searchBtn;

    @FindBy(css = "div.s-main-slot")
    private WebElement results;

    // Actions

    public void searchProduct(String product) {
        type(searchBox, product);
        click(searchBtn);
    }

    public boolean isResultsDisplayed() {
        return isDisplayed(results);
    }
}