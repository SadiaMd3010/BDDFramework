package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;


public class CartPage {
    public WebDriver driver;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//a[@class='cart-icon']")
    public WebElement cartIcon;

    @FindBy(xpath = "//button[text()='PROCEED TO CHECKOUT']")
    public WebElement proceedToCheckOutBtn;


    @FindBy(xpath = "//p[@class='product-name']")
    public WebElement productName;

    @FindBy(xpath = "//button[text()='Apply']")
    public WebElement applyBtn;

    @FindBy(xpath = "//button[text()='Place Order']")
    public WebElement placeOrderBtn;

    public void validateProduct() throws InterruptedException {
        cartIcon.click();
        proceedToCheckOutBtn.click();
        Thread.sleep(1000);
    }

    public String findProductName() {
        return productName.getText();
    }

    public boolean verifyApplyBtn() {
        return applyBtn.isDisplayed();
    }

    public boolean verifyPlaceOrderBtn() {
        return placeOrderBtn.isDisplayed();
    }
}
