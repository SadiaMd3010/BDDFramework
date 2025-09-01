package testrunner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "@target/failed_scenarios.txt",
        glue={"stepdefinitions","hooks"},
        monochrome = true,
        plugin = {"pretty","html:target/cucumber.html",
        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)
public class FailedTestRunner extends AbstractTestNGCucumberTests {
}
