package conceptmain.driverfactory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.PageFactory;

public class AFPDriver {

    public static WebDriver openAFPModule(){
        System.setProperty("webdriver.edge.driver","C:\\SOFT\\msedgedriver.exe");
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--user-data-dir=C:\\Users\\K167164\\AppData\\Local\\Microsoft\\Edge\\User Data\\Default");
        options.addArguments("--profile-directory=Default");
        options.addArguments("--force-device-scale-factor=0.9");
        WebDriver AFPDriver=new EdgeDriver(options);
      // some libs read this env var into a sys prop
        AFPDriver.get("https://stageinvoicing.dwp-estates-integrator.co.uk/invoicing/PreapproveAFP");
        AFPDriver.manage().window().maximize();
        return AFPDriver;
    }
}
