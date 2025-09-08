package pages.globalsqa;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import utils.ExtentReportHelper;

public class SamplePageTestPage {
    private WebDriver driver;
    private ExtentTest test;

    @FindBy(tagName = "h1")
    private WebElement header;

    @FindBy(id = "g2599-experienceinyears")
    private WebElement experienceInYearsDropdown;

    @FindBy(id = "g2599-name")
    private WebElement nameInput;

    @FindBy(id = "g2599-email")
    private WebElement emailInput;

    public SamplePageTestPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void checkTitleDisplay() {
        this.test.log(Status.INFO, "Validating that title \"Sample Page Test\" is displayed");
        Assert.assertEquals(this.header.getText(), "Sample Page Test");
        this.test.log(Status.PASS, "Title \"Sample Page Test\" is displayed");
    }

    public void selectOptionFiveToSeven() {
        this.test.log(Status.INFO, "Check for \"Experience In Years\" dropdown");
        Assert.assertTrue(this.experienceInYearsDropdown.isDisplayed());
        this.test.log(Status.PASS, "\"Experience In Years\" dropdown is displayed");
        this.test.log(Status.INFO, "Selecting 5-7 option");
        Select select = new Select(experienceInYearsDropdown);
        select.selectByValue("5-7");
        this.test.log(Status.PASS, "Option 5-7 is selected");
        ExtentReportHelper.addScreenshotToReport(Status.INFO, test, driver);
    }

    public void enterName(String name) {
        this.test.log(Status.INFO, "Entering name \""+ name +"\" into the name field");
        this.nameInput.sendKeys(name);
        test.log(Status.PASS, "Name \""+ name +"\" is successfully entered");
    }

    public void enterEmail(String email) {
        this.test.log(Status.INFO, "Entering email \""+ email +"\"  into the email field");
        this.emailInput.sendKeys(email);
        test.log(Status.PASS, "Email \""+ email +"\" is successfully entered");
    }

    public void clearName() {
        this.test.log(Status.INFO, "Clearing name field");
        this.nameInput.clear();
        test.log(Status.PASS, "Name is successfully cleared");
    }

    public void clearEmail() {
        this.test.log(Status.INFO, "Clearing email field");
        this.emailInput.clear();
        test.log(Status.PASS, "Email is successfully cleared");
    }

    public void fillNameAndEmailFields(String name, String email) {
        this.test.log(Status.INFO, "Filling name field with " + name +
                " and email field with " + email);
        enterName(name);
        enterEmail(email);
        this.test.log(Status.PASS, "Name and email are successfully entered");
        ExtentReportHelper.addScreenshotToReport(Status.INFO, test, driver);
    }

    public void clearNameAndEmailFields() {
        this.test.log(Status.INFO, "Clearing name and email fields");
        clearName();
        clearEmail();
        this.test.log(Status.PASS, "Name and email fields are successfully cleared");
        ExtentReportHelper.addScreenshotToReport(Status.INFO, test, driver);
    }
}
