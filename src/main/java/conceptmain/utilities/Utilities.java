package conceptmain.utilities;

import conceptmain.driverfactory.ManageDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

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
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
 //New
    public void waitTillElementCLickableByAndClick(By by){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element=wait.until(ExpectedConditions.elementToBeClickable(by));
        element.click();
    }

    //new
    public void waitTillProcessingIsGone(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> spinner = driver.findElements(By.xpath("//*[text()='Processing']"));
        if(!spinner.isEmpty() && spinner.get(0).isDisplayed()){
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[text()='Processing']")));
        }
    }
  //new
    public void sendFirstTwoChar(WebElement element,String string){
        if(string == null || string.length()<2){
            throw new IllegalArgumentException("Input must have atleast 2 characters");
        }
        String firstTwoChar=string.substring(0,2);
        element.sendKeys(firstTwoChar);
    }
    //new

    public void clickAndClearTab(WebElement element){
        waitTillElementisVisibleorclickable(element);
        element.click();
        element.clear();
    }
    //new
    public void selectByClickingShowMore(By option, By showmoreTab) throws InterruptedException {
        int max=20;
        int clicks=0;
        while (clicks < max) {
            List<WebElement> matchOptions =driver.findElements(option);
            if (!matchOptions.isEmpty() && matchOptions.get(0).isDisplayed()) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",matchOptions.get(0));
                Thread.sleep(500);
                waitTillElementisVisibleorclickable(matchOptions.get(0));
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();",matchOptions.get(0));
               /* matchOptions.get(0).click();*/
                /*Thread.sleep(500);*/
                log.info("if implemented"+matchOptions.get(0));
                break;
            } else {
                List<WebElement> showMoreElements= driver.findElements(showmoreTab);
                if(!showMoreElements.isEmpty()){
                    WebElement showMore=showMoreElements.get(0);
                    if(showMore.isDisplayed() && showMore.isEnabled()){
                        showMore.click();
                        clicks++;
                    }else{
                        System.out.println("showmore is disabled");
                        break;
                    }
                }else{
                    System.out.println("showmore not present");
                    break;
                }

            }
        }
    }

    public void clickUsingJavaScript(WebElement element){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);

    }
   public void executeCloseWindow(int num){
        int start=1;
        while(start<=num){
            driver.close();
            start++;
        }
   }

    public void getallWindoeNames(){
        Set<String> windoes=driver.getWindowHandles();
        for(String win:windoes){
            System.out.println(driver.switchTo().window(win).getTitle());
        }
    }
    //new
    public void waitTillNumberOfWindowsAppear(int total){
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        wait.until(driver->driver.getWindowHandles().size()==total);
        System.out.println("windows Open = "+total);
    }
    public void switchTONumberedWindow(int position) throws InterruptedException {
        Set<String> allWindows=driver.getWindowHandles();
        List<String> handleList=new ArrayList<>(allWindows);
        int index=position-1;

        if(index<0 || index>=handleList.size()) throw new InterruptedException("Invalid window position: " + position +
                ". Only " + handleList.size() + " windows currently open");

        String targethandle=handleList.get(index);
        driver.switchTo().window(targethandle);

    }
    public void impliwaitinmillis(int num){
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(num));
    }

    public void clickUsingAction(WebElement element){
        Actions action=new Actions(driver);
        action.moveToElement(element).doubleClick().perform();
    }
 //for new entity lognotes,quotes
    public void switchDriverToNewWindow(String string){
        Set<String> allpages=driver.getWindowHandles();
        System.out.println(allpages);
        for (String window:allpages){
            System.out.println(driver.switchTo().window(window).getTitle());
            if (driver.getTitle().contains(""+string+"")){
                driver.switchTo().window(window);
                break;
            }

        }
        System.out.println(driver.getTitle());
    }

    public String getCurrentWindowName(){
       return driver.getTitle();
    }
    public void maximizeWindow(){
        driver.manage().window().maximize();
    }
    public void clickOnBy(By by){

    }

}
