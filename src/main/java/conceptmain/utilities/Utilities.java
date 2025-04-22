package conceptmain.utilities;

import conceptmain.driverfactory.ManageDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Objects;

public class Utilities extends ManageDriver {

    public static final Logger log;
    static {
        log = LogManager.getLogger(Utilities.class);
    }
    public void clickonElementsimple(WebElement element){
        element.click();
    }

    public String fetchText(WebElement element){
        return element.getText();
    }


    public void waitpageload(int digit) {
        new WebDriverWait(driver, Duration.ofSeconds(digit))
                .until(WebDriver -> Objects.requireNonNull(((JavascriptExecutor) WebDriver)
                        .executeScript("return document.readyState")).equals("complete"));
    }
    public void waitTillElementisVisibleorclickable(WebElement element){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
    public void clickAndClearTab(WebElement element){
        element.click();
        element.clear();
    }
    public void selectByClickingShowMore(By option, By showmoreTab) throws InterruptedException {
        int max=20;
        int clicks=0;
        while (clicks < max) {
            List<WebElement> matchOptions =driver.findElements(option);
            if (!matchOptions.isEmpty() && matchOptions.get(0).isDisplayed()) {
                matchOptions.get(0).click();
                Thread.sleep(500);
                log.info("if implemented");
                break;
            } else {
                WebElement showMore= driver.findElement(showmoreTab);
                showMore.click();
                log.info("Else implemented");
                clicks++;
            }
        }
    }


}
