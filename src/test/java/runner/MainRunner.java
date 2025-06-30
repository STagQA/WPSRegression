package runner;


import conceptmain.utilities.CucumberReportGenerator;
import io.cucumber.java.AfterAll;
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
        if(rerunFile.exists() && rerunFile.length()>0){
            System.out.println("RERUNNING FAILED SCENARIOS");
            org.junit.runner.JUnitCore.runClasses(Rerun.class);
        }else{
            System.out.println("NO FAILED SCENARIOS");
        }
        CucumberReportGenerator.generateReport();
    }
}
