package conceptmain.utilities;

import conceptmain.driverfactory.AFPDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Objects;

public class AFPUtilities extends AFPDriver {
    public static final Logger log;

    static {
        log = LogManager.getLogger(Utilities.class);
    }
    public void waitpageloadTitlechange(WebDriver driver, int digit) {
        new WebDriverWait(driver, Duration.ofSeconds(digit))
                .until(WebDriver -> Objects.requireNonNull(((JavascriptExecutor) WebDriver)
                        .executeScript("return document.readyState")).equals("complete"));
    }
    public  void waitForPageReady(WebDriver d, Duration timeout) {
        new WebDriverWait(d, timeout).until(driver -> {
            String rs = (String)((JavascriptExecutor)driver).executeScript("return document.readyState");
            boolean docComplete = "complete".equals(rs);
            Boolean jqIdle = Boolean.TRUE;
            try {
                jqIdle = (Boolean)((JavascriptExecutor)driver)
                        .executeScript("return window.jQuery ? jQuery.active === 0 : true");
            } catch (Exception ignore) {}
            return docComplete && jqIdle.booleanValue();
        });
    }

    public  String getStableTitle(WebDriver driver, Duration timeout) {
        return new FluentWait<>(driver)
                .withTimeout(timeout)
                .pollingEvery(Duration.ofMillis(200))   // adjust polling interval
                .ignoring(StaleElementReferenceException.class)
                .until(d -> {
                    String t1 = d.getTitle();
                    String t2 = d.getTitle();
                    return (t1 != null && t1.equals(t2)) ? t1 : null;
                });
    }

    public boolean isDisplayed(WebDriver driver,By by){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
        boolean result=element.isDisplayed();
        return result;
    }

    public void waitpageload(WebDriver driver,int digit) {
        new WebDriverWait(driver, Duration.ofSeconds(digit))
                .until(WebDriver -> Objects.requireNonNull(((JavascriptExecutor) WebDriver)
                        .executeScript("return document.readyState")).equals("complete"));
    }


}
