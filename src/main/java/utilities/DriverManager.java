package utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import static java.time.temporal.ChronoUnit.SECONDS;

public class DriverManager {
    public WebDriver driver;

    public WebDriver WebDriverManager() throws IOException {
        Properties properties = new Properties();
        FileInputStream fs = new FileInputStream(System.getProperty("user.dir")+"//src//test//resources//config//global.properties");
        properties.load(fs);

        if(driver==null) {
            System.setProperty("webdriver.chrome.driver", "/Users/003AJB744/Desktop/Chromedriver/chromedriver.exe");
            driver = new ChromeDriver();
            driver.get(properties.getProperty("url"));
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.of(10, SECONDS));
        }
            return driver;
    }
}
