package runner;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.junit.runner.RunWith;
import steps.AssignResourceSteps;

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

    // Set a system property so logging config (or code) can react
    /*static {
        // Ensure the expected config is used and appenders are (re)opened
        System.setProperty("log4j.configurationFile", "propertiesfile/log4j2.properties"); // adjust if needed
        LoggerContext ctx = (LoggerContext) LogManager.getContext(false);
        ctx.reconfigure();  // <— re-open appenders for the rerun
        Logger refreshedlog=LogManager.getLogger(Rerun.class);
        refreshedlog.info("=================RERUN FAILED SCENARIOS STARTED=========================");
        refreshedlog.info("=================RERUN FAILED SCENARIOS STARTED=========================");
        refreshedlog.info("=================RERUN FAILED SCENARIOS STARTED=========================");
    }*/

}
