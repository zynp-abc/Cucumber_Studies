package sirket_ismi.runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(

        plugin = {
                "pretty",
                "html:target/default-cucumber-reports.html",
                "json:target/json-reports/cucumber.json",
                "junit:target/xml-report/cucumber.xml",
                "rerun:TestOutput/failed_scenario.txt"

        },

        features = "src/test/resources/features",
       glue = {"sirket_ismi/stepDefinitions","sirket_ismi/hooks"},
        tags = "@US011",
        dryRun = false,

        monochrome = false

)
public class Runner {
}
