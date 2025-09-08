package pages.globalsqa;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.ExtentReportHelper;

import java.util.List;

public class AutoCompletePage {
    private WebDriver driver;
    private ExtentTest test;
    private WebElement searchedName;

    @FindBy(tagName = "h1")
    private WebElement headerTitle;

    @FindBy(css = "iframe.demo-frame")
    private WebElement iframe;

    @FindBy(id = "search")
    private WebElement searchInput;

    @FindBy(css = "ul#ui-id-1 > li")
    private List<WebElement> searchResults;

    public AutoCompletePage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void validateTitle() {
        this.test.log(Status.INFO, "Validating if title \"Auto Complete\" is present");
        Assert.assertEquals(this.headerTitle.getText(), "Auto Complete");
        this.test.log(Status.PASS, "Title \"Auto Complete\" is present");
    }

    public void switchToIframe() {
        this.test.log(Status.INFO, "Switching to iframe");
        driver.switchTo().frame(this.iframe);
    }

    public void validateSearchInput() {
        this.test.log(Status.INFO, "Validating if search input is present");
        Assert.assertTrue(searchInput.isDisplayed(), "Search input is not displayed");
        this.test.log(Status.PASS, "Search input is present");
    }

    public void fillSearchInput() {
        this.test.log(Status.INFO, "Filling search input with \"and\"");
        this.searchInput.sendKeys("and");
        this.test.log(Status.PASS, "Search input is filled with \"and\"");
    }

    public void validateDropdownResult() {
        this.test.log(Status.INFO, "Validating if value \"anders andersson\" is present");
        boolean isValueFound = false;
        for (int i = 0; i < searchResults.size(); i++) {
            if (searchResults.get(i).getText().equals("anders andersson")) {
                searchedName = searchResults.get(i);
                this.test.log(Status.PASS, "Value \"anders andersson\" is present");
                isValueFound = true;
            }
        }
        Assert.assertTrue(isValueFound, "Value \"anders andersson\" is not present");
    }

    public void selectSearchResult() {
        test.log(Status.INFO, "Selecting search result value \"anders andersson\"");
        searchedName.click();
        test.log(Status.PASS, "Value \"anders andersson\" is selected");
        ExtentReportHelper.addScreenshotToReport(Status.INFO, test, driver);
    }
}
