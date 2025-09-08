package pages.petStore;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class AngelFishPage {
    @FindBy(xpath = "//td[text()='Angelfish']")
    private WebElement angleFishText;

    @FindBy(tagName = "font")
    private WebElement angleFishId;

    private WebDriver driver;
    private ExtentTest test;

    public AngelFishPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void checkAngleFishDisplay() {
        this.test.log(Status.INFO, "Validating that search results returns \"Angelfish\"");
        Assert.assertTrue(this.angleFishText.isDisplayed(), "\"Angelfish\" is not displayed");
        this.test.log(Status.PASS, "Angelfish is displayed - name \"Angelfish\" is present");
    }

    public void checkAngleFishIdDisplay() {
        this.test.log(Status.INFO, "Logging Product ID (FI-SW-01)");
        Assert.assertEquals(this.angleFishId.getText(), "FI-SW-01");
        this.test.log(Status.PASS, "Angelfish id is: " + this.angleFishId.getText());
    }

}
