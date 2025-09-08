package pages.globalsqa;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class GlobalSqaHomePage {
    private WebDriver driver;
    private ExtentTest test;

    @FindBy(css = "img[alt='GlobalSQA']")
    private WebElement logo;

    @FindBy(xpath = "//button[@aria-label='Consent']")
    private WebElement consentButton;

    @FindBy(css = "li#menu-item-2822")
    private WebElement navigationDropdown;

    @FindBy(css = "#menu li#menu-item-2846 > a")
    private WebElement samplePageLink;

    public GlobalSqaHomePage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void clickConsentButton() {
        this.test.log(Status.INFO, "Removing consent pop up by clicking on the consent button");
        consentButton.click();
        this.test.log(Status.PASS, "Pop up is no longer displayed");
    }

    public void validateLogoDisplay() {
        this.test.log(Status.INFO, "Validating that logo is displayed");
        Assert.assertTrue(logo.isDisplayed(), "Logo is not displayed");
        this.test.log(Status.PASS, "Logo is displayed");
    }

    public void findNavigationDropdown() {
        this.test.log(Status.INFO, "Checking in navigation for \"Tester's Hub\" " +
                        "for displaying dropdown with option \"Sample Page Test\"");
        Assert.assertTrue(this.navigationDropdown.isDisplayed(),
                "\"Tester's Hub\" is present");
        this.test.log(Status.PASS, "\"Tester's Hub\" link for opening dropdown is present");
    }

    public void hoverNavigationDropdown() {
        this.test.log(Status.INFO, "Hover link \"Tester's Hub\" for opening dropdown");
        Actions actions = new Actions(driver);
        actions.moveToElement(navigationDropdown).perform();
        this.test.log(Status.PASS, "Link \"Tester's Hub\" is hovered, options are displayed");
    }

    public void clickSamplePageLink() {
        this.test.log(Status.INFO, "Clicking on the \"Sample Page Test\" option");
        samplePageLink.click();
        this.test.log(Status.PASS, "\"Sample Page Test\" options is clicked");
    }

    public void addEndpointToUrl(String url) {
        this.test.log(Status.INFO, "Adding endpoint to url: " + url);
        driver.get("https://www.globalsqa.com/" + url);
    }

}
