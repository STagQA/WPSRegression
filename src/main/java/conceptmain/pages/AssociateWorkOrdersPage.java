package conceptmain.pages;

import conceptmain.utilities.AssociatedtestContext;
import conceptmain.utilities.Utilities;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AssociateWorkOrdersPage extends Utilities {
    public AssociateWorkOrdersPage() {
        PageFactory.initElements(driver, this);
    }

    /*@FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_fsiGridTaskWorkOrders_innerGrid_ctl00__0")
    WebElement linkedWO;*/
    By linkedWO=By.id("ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_fsiGridTaskWorkOrders_innerGrid_ctl00__0");
    public boolean verifyWOIsVisible(){
        try {
            WebElement element = driver.findElement(linkedWO);
            return element.isDisplayed();
        }catch(NoSuchElementException e){
            return false;
        }
    }
    public void clickOnAssocitedWO(){
       /* WebElement element;*/
     try {
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement element=driver.findElement(linkedWO);
         ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
         wait.until(ExpectedConditions.elementToBeClickable(element));
        /* WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         element = wait.until(ExpectedConditions.elementToBeClickable(linkedWO));
         ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
         wait.until(ExpectedConditions.elementToBeClickable(element));*/
         try {
             element.click();
         } catch (ElementClickInterceptedException e) {
             log.info("Element not able to click normally,USing JS");
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("arguments[0].click()", element);
         }
     }catch(TimeoutException te){
         throw new RuntimeException("Element not clickable: "+linkedWO,te);
        }

    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_Edit")
    WebElement associatedWOEditButton;
    public void clickonAssociatedWoEditButton(){
        associatedWOEditButton.click();
    }

    @FindBy(id="ctl00_ctl00_ToolbarEx_AssociateNewWorkOrdersKey")
    WebElement linkNewWorkOrderButton;
    public void clickOnLinkNewWorkOrderButton(){
        linkNewWorkOrderButton.click();
    }

    By WONameLocator=By.id("ctl00_ctl00_detailHeaderPlaceHolder_labelDisplayText");
    public void saveChildWOName(){
        WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(WONameLocator));
        JavascriptExecutor js= (JavascriptExecutor) driver;
        String value =(String)js.executeScript("return arguments[0].value;",element);
        System.out.println(value);
        AssociatedtestContext.setWorkOrderName(value);
    }

}
