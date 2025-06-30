package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(  features="@target/failed_scenarios.txt",
        glue= "steps"
        ,plugin = {"pretty"
        ,"html:target/rerun-report/cucumber.html"
        ,"json:target/rerun-report/cucumber.json"
}
        ,monochrome = true
)
public class Rerun {
}
