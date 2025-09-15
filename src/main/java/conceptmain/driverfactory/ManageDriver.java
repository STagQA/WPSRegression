package conceptmain.driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import conceptmain.propertyreader.PropertyReader;

import java.time.Duration;

public class ManageDriver {
    public static WebDriver driver;
    public String baseUrl= PropertyReader.getInstance().getProperty("baseUrl");

   /* public ManageDriver(){
        PageFactory.initElements(driver,this);
    }*/

    public void selectBrowser(String browser){
        if(browser.equalsIgnoreCase("chrome")){
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--force-device-scale-factor=0.9"); // 90% zoom
            driver= new ChromeDriver(options);
        }else if(browser.equalsIgnoreCase("firefox")){
            driver=new FirefoxDriver();
        }else if(browser.equalsIgnoreCase("edge")){
            driver=new EdgeDriver();
          /*  EdgeOptions options = new EdgeOptions();
            options.addArguments("--force-device-scale-factor=0.9");
            driver=new EdgeDriver(options);*/
        }else {
            System.out.println("Wrong browser name");
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        driver.get(baseUrl);
    }

    public void closebrowser(){
        if(driver != null){
            driver.quit();
        }
    }
}
