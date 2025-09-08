package testScripts;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.globalsqa.GlobalSqaHomePage;
import pages.petStore.CatalogPage;
import pages.petStore.PetStoreHomePage;
import utils.ConfigFileReader;
import utils.ExtentReportHelper;
import utils.WebDriverHelper;

import java.lang.reflect.Method;

public class BaseTest {
    protected WebDriver driver;
    protected static ExtentReports reports;
    protected ExtentTest test;

    @BeforeSuite(alwaysRun = true)
    public void setUpReport() {
        reports = ExtentReportHelper.createReport("Demo_test_report");
    }

    @BeforeMethod
    @Parameters("configFile")
    public void setUpBrowser(String configFile, Method method) {
        ConfigFileReader configFileReader = new ConfigFileReader(configFile);
        String testName = method.getAnnotation(Test.class).testName();
        String description = method.getAnnotation(Test.class).description();

        test = ExtentReportHelper.createTest(reports,
                "[" + configFileReader.getPropertyValue("project.name") + "] " + testName,
                description);
        test.assignAuthor(configFileReader.getPropertyValue("author"));
        this.driver = WebDriverHelper.setUpWebDriverManager(configFileReader.getBrowser());
        WebDriverHelper.openBrowser(configFileReader.getUrl(), driver);
    }

    @AfterMethod
    public void tearDown(ITestResult testResult) {
        ExtentReportHelper.checkIfTestDidFail(testResult, test, driver);
        WebDriverHelper.closeBrowser(driver);
    }

    @AfterTest
    public void createReport() {
        ExtentReportHelper.generateReport(reports);
    }

    public void openPetStoreAndEnter() {
        PetStoreHomePage homePage = new PetStoreHomePage(driver, test);
        CatalogPage catalogPage = new CatalogPage(driver, test);

        homePage.validatePetStoreHomePageTitle();
        homePage.validateStoreEnterLink();
        catalogPage.validateLogoIsDisplayed();
    }

    public void navigateToSamplePage() {
        GlobalSqaHomePage homePage = new GlobalSqaHomePage(driver, test);

        homePage.clickConsentButton();
        homePage.validateLogoDisplay();
        homePage.findNavigationDropdown();
        homePage.hoverNavigationDropdown();
        homePage.clickSamplePageLink();
    }

}