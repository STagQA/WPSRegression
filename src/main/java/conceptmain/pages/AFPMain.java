package conceptmain.pages;

import conceptmain.utilities.AFPUtilities;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AFPMain extends AFPUtilities {
    AFPUtilities aut=new AFPUtilities();
    //clicking on maintabs is over here
    WebDriver edgeDriver;
    public AFPMain(WebDriver driver) {
        this.edgeDriver=driver;
        PageFactory.initElements(edgeDriver, this);
    }


    public void clickonMainOption(String string){
        By mainPanelOptionLocator = By.xpath("//a[@href='"+string+"']");
        WebDriverWait wait=new WebDriverWait(edgeDriver, Duration.ofSeconds(10));
        WebElement mainPanelOption=wait.until(ExpectedConditions.elementToBeClickable(mainPanelOptionLocator));
        String oldurl= edgeDriver.getCurrentUrl();
        mainPanelOption.click();
        String newurl= edgeDriver.getCurrentUrl();
        for(int i=0;i<2;i++){
            if(newurl.equals(oldurl)){
                edgeDriver.navigate().refresh();
                mainPanelOption.click();
            }else continue;
        }
        edgeDriver.navigate().refresh();
        aut.waitForPageReady(edgeDriver,Duration.ofSeconds(5));
        System.out.println(newurl);
    }
}
