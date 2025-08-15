package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;

@CucumberOptions(
    features = "src/test/resources/Features",
    glue = "Stepdefinitions",
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "junit:target/cucumber-reports/Cucumber.xml"
    },
    monochrome = true
)
@Test // <-- This makes TestNG pick it up
public class CucumberTestNGRunner extends AbstractTestNGCucumberTests {
}
