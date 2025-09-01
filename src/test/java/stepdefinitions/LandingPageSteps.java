package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LandingPage;
import utilities.TestContextSetUp;


public class LandingPageSteps {
    TestContextSetUp testContextSetUp;
    LandingPage landingPage;

    public LandingPageSteps(TestContextSetUp testContextSetUp) {
        this.testContextSetUp = testContextSetUp;
        this.landingPage=testContextSetUp.pageObjectManager.LandingPage();
    }

    @Given("user is on GreenCart Landing page")
    public void user_is_on_green_cart_landing_page() {

    }

    @When("user searches with short name {string} and extracts the actual name of the product")
    public void user_searches_with_short_name_and_extracts_the_actual_name_of_the_product(String shortName) throws InterruptedException {
        testContextSetUp.setShortName(shortName);
        landingPage.searchItem(shortName);
        Thread.sleep(1000);
        testContextSetUp.landingPageProductName= landingPage.findProductName().split("-")[0].trim();
    }

    @When("user searches with short name {string} and adds to cart")
    public void userSearchesWithShortNameAndAddsToCart(String name) throws InterruptedException {
        testContextSetUp.setShortName(name);
        landingPage.searchItem(testContextSetUp.getShortName());
        Thread.sleep(1000);
        landingPage.increaseCountAndAddToCart();
        testContextSetUp.landingPageProductName= landingPage.findProductName().split("-")[0].trim();
    }
}
