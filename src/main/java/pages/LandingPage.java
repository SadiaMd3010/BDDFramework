package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {

    public WebDriver driver;
    public LandingPage (WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//input[@class='search-keyword']")
    public WebElement search;

    @FindBy(xpath = "//h4[@class='product-name']")
    public WebElement productName;

    @FindBy(xpath = "//a[text()='+']")
    public WebElement increment;

    @FindBy(xpath = "//button[text()='ADD TO CART']")
    public WebElement addtoCart;

    public void searchItem(String name) {
        search.sendKeys(name);
    }

    public String findProductName() {
        return productName.getText();
    }


    public void increaseCountAndAddToCart() throws InterruptedException {
        for(int i=1;i<=3;i++) {
            increment.click();
        }
        addtoCart.click();
        Thread.sleep(2000);
    }
}
