package pages;

import org.openqa.selenium.WebDriver;
import utilities.GenericUtils;
import utilities.TestContextSetUp;

public class PageObjectManager {
    public WebDriver driver;
    public LandingPage landingPage;
    public OffersPage offersPage;
    public GenericUtils genericUtils;
    public CartPage cartPage;

    public PageObjectManager(WebDriver driver, GenericUtils genericUtils) {
        this.driver=driver;
        this.genericUtils=genericUtils;
    }

    public LandingPage LandingPage() {
        return landingPage= new LandingPage(driver);
    }

    public OffersPage OffersPage() {
        return offersPage = new OffersPage(driver,genericUtils);
    }

    public CartPage CartPage() {
        return cartPage= new CartPage(driver);
    }
}
