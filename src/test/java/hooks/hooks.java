package hooks;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import utilities.TestContextSetUp;

import java.io.File;
import java.io.IOException;

public class hooks {

    public TestContextSetUp testContextSetUp;

    public hooks(TestContextSetUp testContextSetUp) {
        this.testContextSetUp=testContextSetUp;
    }

    @After
    public void tearDown() throws IOException {
        testContextSetUp.driverManager.WebDriverManager().quit();
    }

    @AfterStep
    public void addScreenshot(Scenario scenario) throws IOException, InterruptedException {
        if(scenario.isFailed()) {
            Thread.sleep(1000);
            File src = ((TakesScreenshot)testContextSetUp.driverManager.WebDriverManager())
                    .getScreenshotAs(OutputType.FILE);
           byte[] fileContent= FileUtils.readFileToByteArray(src);
            scenario.attach(fileContent,"image/png","image");

        }
    }
}
