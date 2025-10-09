package runner;


//import conceptmain.utilities.CucumberReportGenerator;
import io.cucumber.java.AfterAll;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.core.LoggerContext;
import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import java.io.File;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TestRunner.class
})
public class MainRunner {
    @AfterClass
    public static void rerun() throws Exception{
        File rerunFile=new File("target/failed_scenarios.txt");

        //logger re append logic
        System.setProperty("log4j.configurationFile", "src/test/resources/propertiesfile/log4j2.properties"); // adjust path
        System.setProperty("runType", "RERUN"); // optional if you want routing per run type

        LoggerContext ctx = (LoggerContext) LogManager.getContext(false);
        ctx.reconfigure();

        // 2) Get a fresh logger bound to the reconfigured context
        Logger log = LogManager.getLogger(MainRunner.class);

        if(rerunFile.exists() && rerunFile.length()>0){
            System.out.println("RERUNNING FAILED SCENARIOS");
            log.info("========================================================");
            log.info("=================  RERUN STARTED  ======================");
            log.info("========================================================");
            org.junit.runner.JUnitCore.runClasses(Rerun.class);
        }else{
            System.out.println("NO FAILED SCENARIOS");
        }
        CucumberReportGenerator.generateReport();
    }
}
