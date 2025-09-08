package testScripts;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.globalsqa.AutoCompletePage;
import pages.globalsqa.GlobalSqaHomePage;
import pages.globalsqa.SamplePageTestPage;

public class GlobalSgaPageTest extends BaseTest {
    @Test(testName = "Test3: Check experience in year selection",
            description = "Navigate to 'Sample page Test' page and check dropdown selection.",
            groups = {"Smoke", "Regression"}
    )
    public void checkDropdownSelection() {
        SamplePageTestPage samplePageTestPage = new SamplePageTestPage(driver, test);

        navigateToSamplePage();

        samplePageTestPage.checkTitleDisplay();
        samplePageTestPage.selectOptionFiveToSeven();

    }

    @DataProvider(name = "userData")
    public Object[][] getUserData() {
        return new Object[][]{
                {"Lina", "lina@example.com"},
                {"Jonas", "jonas@mail.com"},
                {"Laura", "laura@test.com"}
        };
    }

    @Test(dataProvider = "userData", testName = "Test4: Fill user data",
            description = "Run test with all data values indicated at data provider: " +
                    "navigate to 'Sample page Test' page," +
                    " fill and empty name and email fields.",
            groups = {"Regression"}
    )
    public void checkFillingOfUserFields(String name, String email) {
        SamplePageTestPage samplePageTestPage = new SamplePageTestPage(driver, test);

        navigateToSamplePage();

        samplePageTestPage.checkTitleDisplay();
        samplePageTestPage.fillNameAndEmailFields(name, email);
        samplePageTestPage.clearNameAndEmailFields();
    }

    @Test(testName = "Test5: Check search result display",
            description = "Navigate to 'Auto complete' page" +
                    " check if search field displays search matching results.",
            groups = {"Regression"}
    )
    public void checkSearchDropdownResults() {
        GlobalSqaHomePage homePage = new GlobalSqaHomePage(driver, test);
        AutoCompletePage autoCompletePage = new AutoCompletePage(driver, test);

        homePage.clickConsentButton();
        homePage.validateLogoDisplay();
        homePage.addEndpointToUrl("demo-site/auto-complete/");

        autoCompletePage.validateTitle();
        autoCompletePage.switchToIframe();
        autoCompletePage.validateSearchInput();
        autoCompletePage.fillSearchInput();
        autoCompletePage.validateDropdownResult();
        autoCompletePage.selectSearchResult();
    }
}
