package conceptmain.utilities;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import java.io.File;
import java.util.Arrays;
import java.util.List;

public class CucumberReportGenerator {

    public static void generateReport() {
        File reportOutputDirectory = new File("target/combined-report");
        List<String> jsonFiles = Arrays.asList(
                "target/cucumber-report/cucumber.json",
                "target/rerun-report/cucumber.json"
        );

        Configuration config = new Configuration(reportOutputDirectory, "Combined Report");
        config.setBuildNumber("1.0.0");
        config.addClassifications("Platform", System.getProperty("os.name"));
        config.addClassifications("Browser", "Chrome");

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();
    }
}
