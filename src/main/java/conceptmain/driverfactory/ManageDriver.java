package conceptmain.driverfactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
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
            driver=new ChromeDriver();
        }else if(browser.equalsIgnoreCase("firefox")){
            driver=new FirefoxDriver();
        }else if(browser.equalsIgnoreCase("edge")){
            driver=new EdgeDriver();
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
