package pages.petStore;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import java.util.List;

public class FishesPage {
    private WebDriver driver;
    private ExtentTest test;

    @FindBy(tagName = "h2")
    private WebElement title;

    @FindBy(tagName = "td")
    private List<WebElement> fishList;

    public FishesPage(WebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test = test;

        PageFactory.initElements(driver, this);
    }

    public void validateTitle() {
        this.test.log(Status.INFO, "Validating that title \"Fish\" is displayed");
        Assert.assertTrue(this.title.getText().contains("Fish"), "Title \"Fish\" is not displayed");
        this.test.log(Status.PASS, "Title \"Fish\" is displayed");
    }

    public void checkFishesDisplay() {
        this.test.log(Status.INFO, "Checking list of fishes display");
        for (int i = 1; i < this.fishList.size(); i+=2) {
            this.test.log(Status.INFO, "Item name: " + this.fishList.get(i).getText());
        }
        this.test.log(Status.PASS, "List of fishes is displayed");
    }

}
