package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.testng.Assert;
import pages.OffersPage;
import utilities.TestContextSetUp;

public class OfferPageSteps {
    TestContextSetUp testContextSetUp;
    public String offerPageProductName;

    public OfferPageSteps(TestContextSetUp testContextSetUp) {
        this.testContextSetUp = testContextSetUp;
    }


    @Then("user searches for the same short name in offers page to check if product exists")
    public void user_searches_for_the_same_short_name_in_offers_page_to_check_if_product_exists() {
        OffersPage offersPage = testContextSetUp.pageObjectManager.OffersPage();
        offersPage.clickTopDeals();
        testContextSetUp.genericUtils.switchWindows();
        offersPage.searchItem(testContextSetUp.getShortName());
        offerPageProductName=offersPage.getProductName();
        System.out.println("Offer Page Product Name " + offerPageProductName);
    }


    @And("validate product name in offers page matches with landing page")
    public void validateProductNameInOffersPageMatchesWithLandingPage() {
        Assert.assertEquals(testContextSetUp.landingPageProductName,offerPageProductName);
    }

}
