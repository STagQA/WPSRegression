package runner;



import conceptmain.utilities.CucumberReportGenerator;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(  features="src/test/resources/featurefiles",
         glue= "steps"
        ,plugin = {"pretty"
        ,"html:target/cucumber-report/cucumber.html"
        ,"json:target/cucumber-report/cucumber.json"
        ,"rerun:target/failed_scenarios.txt"
         }
         ,tags = "@Smoke and @Temp"
        ,monochrome = true
)
public class TestRunner {


}
