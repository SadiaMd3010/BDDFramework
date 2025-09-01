package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.GenericUtils;

public class OffersPage {
    public WebDriver driver;
    public GenericUtils genericUtils;

    public OffersPage(WebDriver driver,GenericUtils genericUtils) {
        this.driver=driver;
        this.genericUtils=genericUtils;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[text()='Top Deals']")
    public WebElement topDealsLink;

    @FindBy(xpath = "//input[@type='search']")
    public WebElement search;

    @FindBy(xpath = "//tr/td")
    public WebElement productName;

    public void searchItem(String name) {
        search.sendKeys(name);
    }

    public String getProductName() {
        return productName.getText();
    }

    public void clickTopDeals() {
        topDealsLink.click();
    }


}
