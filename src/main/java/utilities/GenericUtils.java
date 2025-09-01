package utilities;

import org.openqa.selenium.WebDriver;

import java.util.Iterator;
import java.util.Set;

public class GenericUtils {
    public WebDriver driver;

    public GenericUtils(WebDriver driver) {
        this.driver=driver;
    }

    public void switchWindows() {
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> it = handles.iterator();
//        String parentWindow = it.next();
//        String childWindow = it.next();
//        driver.switchTo().window(childWindow);
        while(it.hasNext()) {
            driver.switchTo().window(it.next());
            if(driver.getCurrentUrl().contains("offers")) {
                break;
            }
        }
    }
}
