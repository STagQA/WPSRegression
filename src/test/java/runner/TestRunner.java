package runner;



import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(  features="src/test/resources/featurefiles",
         glue= "steps"
        ,plugin = {"pretty"
        ,"html:target/cucumber-report/cucumber.html"
         }
         ,tags = "@Regression"
        ,monochrome = true
)
public class TestRunner {


}
