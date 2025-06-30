package conceptmain.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.gherkin.model.Feature;
import com.aventstack.extentreports.gherkin.model.Scenario;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;

import static conceptmain.driverfactory.ManageDriver.driver;


public class ExtentReportManager {
    private static ExtentReports extent;
    private static ExtentTest feature;
    private static ExtentTest exscenario;

    public static ExtentReports getReporter() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("target/extentreports/extent-report.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Tester");
        }
        return extent;
    }

    public static void createFeature(String featureName) {
        feature = extent.createTest(Feature.class, featureName);
    }

    public static void createScenario(String scenarioName) {
        exscenario = feature.createNode(Scenario.class, scenarioName);
    }

    public static void logStep(String step) {
        exscenario.info(step);
    }

    public static void flushReport() {
        extent.flush();
    }

    public static void logFailure(String message, Throwable throwable) {
        exscenario.log(Status.FAIL, message);
        exscenario.fail(throwable);
    }

    public static void logFailure(String message) {
        exscenario.log(Status.FAIL, message);
    }

    public static void attachScreenshotToReport(String screenshotPath) throws IOException{
        System.out.println(screenshotPath);
        //if else are added
        if(exscenario== null){
            System.out.println("scenario is null can not attech screenshorts");
        }else {
            //String relativePath=screenshotPath.replace("C:/PERSONAL/MAINREPO/latesttest/target/","../");
            System.out.println("Scenario is not null");
            exscenario.fail(MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        }
           /* scenario.fail(MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());*/
    }

}


