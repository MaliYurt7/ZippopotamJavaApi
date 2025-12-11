package us.Zippopotam.runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;
import us.Zippopotam.utilities.ReportGenerator;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"pretty",
                "json:target/cucumber-reports/cucumber.json",
                "rerun:target/rerun.txt"},
        features = "src/test/resources",
        glue = "us/Zippopotam",
       // dryRun = false,
        tags = "@smoke"
)

public class CukesRunner {

    @AfterClass
    public static void report(){
        ReportGenerator.generateReport();
    }
}
