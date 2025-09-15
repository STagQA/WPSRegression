package conceptmain.utilities;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class CucumberReportGenerator {

    public static void generateReport() {
        File reportOutputDirectory = new File("target/combined-report");
        //New to delete old and generate new one
        try {
            if (reportOutputDirectory.exists()) {
                deleteDirectoryRecursively(reportOutputDirectory.toPath());
                System.out.println("Old report deleted successfully.");
            }
        } catch (IOException e) {
            System.err.println("Failed to delete old report directory: " + e.getMessage());
        }
        //Old method
        List<String> jsonFiles = Arrays.asList(
                "target/cucumber-report/cucumber.json",
                "target/rerun-report/cucumber.json"
        );

        //New ended
        Configuration config = new Configuration(reportOutputDirectory, "Combined Report");
        config.setBuildNumber("1.0.0");
        config.addClassifications("Platform", System.getProperty("os.name"));
        config.addClassifications("Browser", "Chrome");

        ReportBuilder reportBuilder = new ReportBuilder(jsonFiles, config);
        reportBuilder.generateReports();
    }
  //Delete old report method
    private static void deleteDirectoryRecursively(Path path) throws IOException {
        Files.walk(path)
                .sorted(Comparator.reverseOrder()) // delete files before directories
                .map(Path::toFile)
                .forEach(File::delete);
    }
}
