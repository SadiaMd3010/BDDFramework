package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

public class LoginPageSteps {
    @Given("user is on NetBanking landing page")
    public void user_is_on_net_banking_landing_page() {

    }


    @When("^user login into application with (.+) and password (.+)$")
    public void user_login_into_application_with_and_password(String userName, String password) {

    }

    @Given("User is on practice landing page")
    public void user_is_on_practice_landing_page() {

    }
    @When("user sign up into application")
    public void user_sign_up_into_application(List<String> data) {
       String firstName = data.get(0);
       String lastName = data.get(1);

    }

    @Then("Home Page is displayed")
    public void home_page_is_displayed() {

    }


    @Then("cards are displayed")
    public void cards_are_displayed() {

    }
//
//    @When("^user login into application with (.+) and password (.+) combination$")
//    public void userLoginIntoApplicationWithAndPasswordCombination(String username, String password) {
//    }
}
