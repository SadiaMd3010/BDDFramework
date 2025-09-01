package stepdefinitions;

import io.cucumber.java.en.Then;
import org.testng.Assert;
import pages.CartPage;
import utilities.TestContextSetUp;

public class CartPageSteps {
    public TestContextSetUp testContextSetUp;
    CartPage cartPage;

    public CartPageSteps(TestContextSetUp testContextSetUp) {
        this.testContextSetUp=testContextSetUp;
        this.cartPage=testContextSetUp.pageObjectManager.CartPage();
    }

    @Then("user checks same product is  added to cart")
    public void user_checks_same_product_is_added_to_cart() throws InterruptedException {
        cartPage.validateProduct();
        String cartProduct = cartPage.findProductName().split("-")[0].trim();
        String expectedName = testContextSetUp.landingPageProductName;
        Assert.assertEquals(expectedName,cartProduct);

    }

    @Then("verify apply and place order buttons are displayed")
    public void verify_apply_and_place_order_buttons_are_displayed() {
          Assert.assertTrue(cartPage.verifyApplyBtn());
          Assert.assertTrue(cartPage.verifyPlaceOrderBtn());


    }
}
