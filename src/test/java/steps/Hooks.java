package steps;

import com.aventstack.extentreports.MediaEntityBuilder;
import conceptmain.utilities.ExtentReportManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import conceptmain.pages.SigninPage;
import conceptmain.propertyreader.PropertyReader;
import conceptmain.utilities.Utilities;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.ThreadContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;


public class Hooks extends Utilities {
    private static boolean isScreenshotFolderCleared = false;


    @Before
    public void setup(Scenario scenario) {
        if (!isScreenshotFolderCleared) {
            clearScreenshotFolder();
            deleteOldExtentReport();
            isScreenshotFolderCleared = true;
        }
        ThreadContext.put("scenarioName", scenario.getName()); // log 4j to add scenario name before
        log.info("=======================SCENARIO:"+scenario.getName()+"   ==============================");
        String featureName = getFeatureNameFromScenario(scenario);
        ExtentReportManager.getReporter();
        ExtentReportManager.createFeature(featureName);

        String uniqueScenarioName = scenario.getName() + " | Line: " + scenario.getLine();
        ExtentReportManager.createScenario(uniqueScenarioName);
        //Browser
        selectBrowser(PropertyReader.getInstance().getProperty("browser"));
        System.out.println("Loogin only once");
        SigninPage sp = new SigninPage();
        sp.enterID();
        sp.enter_password();
        sp.clickonSignInButton();

    }
    //Security test driver set up
  /*  WebDriver bravedriver;
    @Before(value = "@nologinrequire", order = 0)
    public void startBravedriver(){
        String bravepath="C:/Program Files/BraveSoftware/Brave-Browser/Application/brave.exe";
        ChromeOptions options = new ChromeOptions();
        options.setBinary(bravepath);
        options.addArguments("--start-maximized");
        bravedriver = new ChromeDriver(options);

    }*/

//    @After
//    public void tearDown(Scenario scenario) throws IOException {
//        if (scenario.isFailed()) {
//            String scenairoName = scenario.getName().replaceAll(" ", "_");
//            String screenshotPath = takeScreenshot(driver,scenairoName);
//            System.out.println(screenshotPath);
//            ExtentReportManager.logFailure("scenario failed: " + scenario.getName());
//
//            //cuucmber report screenshot attech
//            byte[] screenshotBytes = Files.readAllBytes(Paths.get(screenshotPath));
//            scenario.attach(screenshotBytes, "image/png", "Failure Screenshot");
//
//
//            ExtentReportManager.attachScreenshotToReport(screenshotPath);
//           /* try {
//             *//*   ExtentReportManager.bse64screenshot();*//*
//                ExtentReportManager.attachScreenshotToReport(screenshotPath);
//                System.out.println("attech screen shot executed");
//            } catch (Exception e) {
//                e.printStackTrace();
//            }*/
//              /*takeScreenshot(driver,scenairoName);*/
//        }
//        log.info("========================END SCENARIO====================================");
//        ThreadContext.clearMap();//log4j file
//        ExtentReportManager.flushReport();
//        closebrowser();
//    }


    private String getFeatureNameFromScenario(Scenario scenario) {
        String rawFeatureName = scenario.getUri().toString();
        return rawFeatureName.substring(rawFeatureName.lastIndexOf("/") + 1);
    }
}
