package pages.petStore;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class PetStoreHomePage {
    private WebDriver driver;
    private ExtentTest test;

    @FindBy(tagName = "h2")
    private WebElement petStoreHomeTitle;

    @FindBy(tagName = "a")
    private WebElement storeEnterLink;

    public PetStoreHomePage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void validatePetStoreHomePageTitle() {
        this.test.log(Status.INFO, "Validating that title \"Welcome to JPetStore 6\" is displayed");
        Assert.assertEquals(this.petStoreHomeTitle.getText(), "Welcome to JPetStore 6");
        this.test.log(Status.PASS, "Title \"Welcome to JPetStore 6\" is displayed");
    }

    public void validateStoreEnterLink() {
        this.test.log(Status.INFO, "Clicking on button [Enter the Store]");
        this.storeEnterLink.click();
        this.test.log(Status.PASS, "[Enter the Store] is successfully clicked");
    }
}
