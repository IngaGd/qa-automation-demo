package pages.petStore;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CatalogPage {
    @FindBy(css = "#LogoContent a > img")
    private WebElement logo;

    @FindBy(name = "keyword")
    private WebElement searchInput;

    @FindBy(name = "searchProducts")
    private WebElement searchButton;

    @FindBy(css = "a[href$='FISH']")
    private WebElement fishButton;

    private WebDriver driver;
    private ExtentTest test;

    public CatalogPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void validateLogoIsDisplayed() {
        this.test.log(Status.INFO, "Validating that logo is displayed");
        Assert.assertTrue(this.logo.isDisplayed(), "Logo is not displayed");
        this.test.log(Status.PASS, "Logo is displayed");
    }

    public void checkAngelFishSearch() {
        test.log(Status.INFO, "Enter \"Angelfish\" into search field and click \"Search\" button");
        this.searchInput.sendKeys("Angelfish");
        this.searchButton.click();
        this.test.log(Status.PASS, "Input field accepted input and \"Search\" button was clicked");
    }

    public void clickFishButton() {
        test.log(Status.INFO, "Clicking fish button");
        this.fishButton.click();
        this.test.log(Status.PASS, "Fish button was clicked");
    }

}
