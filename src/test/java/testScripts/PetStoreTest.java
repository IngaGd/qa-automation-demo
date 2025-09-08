package testScripts;

import org.testng.annotations.Test;
import pages.petStore.AngelFishPage;
import pages.petStore.CatalogPage;
import pages.petStore.FishesPage;

public class PetStoreTest extends BaseTest{
    @Test(testName = "Test1: Navigate and check Angel Fish page",
            description = "We are opening pet store page, and searching if Angle fish is displayed.",
            groups = {"Regression"}
    )
    public void checkAngelFishPage() {
        CatalogPage catalogPage = new CatalogPage(driver, test);
        AngelFishPage angelFishPage = new AngelFishPage(driver, test);

        openPetStoreAndEnter();

        catalogPage.checkAngelFishSearch();

        angelFishPage.checkAngleFishDisplay();
        angelFishPage.checkAngleFishIdDisplay();
    }

    @Test(testName = "Test2: Navigate and check list of fishes",
            description = "We are opening petstore page, and searching if list of fishes can be displayed.",
            groups = {"Smoke", "Regression"}
    )
    public void checkFishesDisplay() {
        CatalogPage catalogPage = new CatalogPage(driver, test);
        FishesPage fishesPage = new FishesPage(driver, test);

        openPetStoreAndEnter();

        catalogPage.validateLogoIsDisplayed();
        catalogPage.clickFishButton();

        fishesPage.validateTitle();
        fishesPage.checkFishesDisplay();
    }
}
