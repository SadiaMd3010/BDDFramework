package utilities;

import org.openqa.selenium.WebDriver;
import pages.LandingPage;
import pages.PageObjectManager;

import java.io.IOException;

public class TestContextSetUp {
    public String  landingPageProductName;
    private String shortName;
    public PageObjectManager pageObjectManager;
    public DriverManager driverManager;
    public GenericUtils genericUtils;

    public TestContextSetUp() throws IOException {
        driverManager= new DriverManager();
        pageObjectManager= new PageObjectManager(driverManager.WebDriverManager(),genericUtils);
        genericUtils = new GenericUtils(driverManager.WebDriverManager());
    }

    public String getShortName() {
        return  shortName;
    }

    public void setShortName(String shortName) {
        this.shortName=shortName;
    }
}
