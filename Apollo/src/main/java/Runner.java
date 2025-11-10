import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "FeatureFiles/Apollo.feature", glue = "StepDefinitions", dryRun = false)
public class Runner extends AbstractTestNGCucumberTests {

}
