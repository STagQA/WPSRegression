package conceptmain.driverfactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class AFPDriver {

    public static WebDriver openAFPModule(){
            // Setup WebDriverManager
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();

        // Auto-detect Jenkins environment
        boolean isJenkins = System.getenv("JENKINS_URL") != null ||
                System.getenv("BUILD_NUMBER") != null;

        if (isJenkins) {
            options.addArguments("--headless");
        }

        // Load profile from project
        String profilePath = System.getProperty("user.dir") + "/src/test/resources/firefox-profile";
        File profileDir = new File(profilePath);

        if (profileDir.exists()) {
            FirefoxProfile profile = new FirefoxProfile(profileDir);
            options.setProfile(profile);

        }
        options.addArguments("--force-device-scale-factor=0.9");
        WebDriver driver = new FirefoxDriver(options);

        if (!isJenkins) {
            // Move to main screen and maximize
            driver.manage().window().setPosition(new org.openqa.selenium.Point(0, 0));
            driver.manage().window().maximize();
        }

        driver.get("https://stageinvoicing.dwp-estates-integrator.co.uk/invoicing/PreapproveAFP");

        // Wait for page load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return driver;


      /*  EdgeOptions options = new EdgeOptions();
        String profilePath = Paths.get(System.getProperty("user.dir"), "test-profile").toString();
       *//* options.addArguments("--user-data-dir="+profilePath);
        options.addArguments("--profile-directory=Default");*//*
        options.addArguments("--force-device-scale-factor=0.9");
        WebDriver AFPDriver=new EdgeDriver(options);
      // some libs read this env var into a sys prop
        AFPDriver.get("https://stageinvoicing.dwp-estates-integrator.co.uk/invoicing/PreapproveAFP");
        AFPDriver.manage().window().maximize();
        return AFPDriver;*/
    }
}
