package qa.testRunner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
        features = "src/test/java/qa/features",
        glue="qa.stepDefinitions",
        plugin = {"pretty","json:target/cucumber.json","html:target/cucumber-report.html"},
       monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}