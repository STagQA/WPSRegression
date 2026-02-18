package conceptmain.utilities;

import conceptmain.driverfactory.ManageDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.*;
import java.util.logging.SimpleFormatter;

public class Utilities extends ManageDriver {

    public static final Logger log;

    static {
        log = LogManager.getLogger(Utilities.class);
    }

    public void clickonElementsimple(WebElement element) {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.elementToBeClickable(element)).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    public String fetchText(WebElement element) {
        return element.getText();
    }


    public void waitpageload(int digit) {
        new WebDriverWait(driver, Duration.ofSeconds(digit))
                .until(WebDriver -> Objects.requireNonNull(((JavascriptExecutor) WebDriver)
                        .executeScript("return document.readyState")).equals("complete"));
    }

    public void waitTillElementisVisibleorclickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(element));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    //New
    public void waitTillElementCLickableByAndClick(By by) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(by));
        element.click();
    }

    //new
    public void waitTillProcessingIsGone() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        List<WebElement> spinner = driver.findElements(By.xpath("//*[text()='Processing']"));
        if (!spinner.isEmpty() && spinner.get(0).isDisplayed()) {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[text()='Processing']")));
        }
    }

    //new
   /* public void sendFirstTwoChar(WebElement element, String string) throws InterruptedException {
        if (string == null || string.length() < 2) {
            throw new IllegalArgumentException("Input must have atleast 2 characters");
        }
        String firstTwoChar = string.substring(0, 2);
        element.sendKeys(firstTwoChar);
        Thread.sleep(500);
        By suggestionLocator = By.xpath("//li[contains(text(),'" + firstTwoChar + "')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.presenceOfElementLocated(suggestionLocator));

        //new

    }*/

    public void typeFirstTwoCharsAndBeginDropdownSearch(WebElement inputField, String fullOptionText, By optionLocator, By showMoreTabLocator) {
        if (fullOptionText == null || fullOptionText.length() < 2) {
            throw new IllegalArgumentException("Input must have at least 2 characters.");
        }

        String firstTwo = fullOptionText.substring(0, 2);

        // Step 1: Click & clear
        inputField.click();
        inputField.clear();

        // Step 2: Type first two chars
        inputField.sendKeys(firstTwo);

        // Step 3: Wait for any dropdown <li> to appear (indicating DOM updated)
        By genericDropdownItem = By.xpath("//li");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(genericDropdownItem));
        } catch (TimeoutException e) {
            System.out.println("Dropdown list did not appear after sending: " + firstTwo);
            log.info("Dropdown list did not appear after sending: " + firstTwo);
        } catch (StaleElementReferenceException e){
            System.out.println("Stale element not found");
            log.info("Stale element");
        }

        // Step 4: Check if exact match is already visible
        WebDriverWait optionWait=new WebDriverWait(driver,Duration.ofSeconds(5));
        try{
            optionWait.ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        }catch(TimeoutException e){
            log.info("Dezired correct option not available yet");
        }
        //refind
        List<WebElement> possibleMatches = driver.findElements(optionLocator);
        for (WebElement match : possibleMatches) {
            try {
                if (match.isDisplayed() && match.getText().trim().equalsIgnoreCase(fullOptionText)) {
                    System.out.println("Desired option already present after typing two characters.");
                    log.info("Desired option already present after typing two characters.");
                    return; // Let selectByClickingShowMore() handle click
                }
            }catch(StaleElementReferenceException ignore){

            }
        }

        // Step 5: If not found, let your show-more logic deal with it
        System.out.println("Desired option NOT visible — will attempt show more scrolling.");
    }

    public void typeFirstFiveCharsAndBeginDropdownSearch(WebElement inputField, String fullOptionText, By optionLocator, By showMoreTabLocator) {
        if (fullOptionText == null || fullOptionText.length() < 2) {
            throw new IllegalArgumentException("Input must have at least 2 characters.");
        }

        String firstTwo = fullOptionText.substring(0, 5);

        // Step 1: Click & clear
        inputField.click();
        inputField.clear();

        // Step 2: Type first two chars
        inputField.sendKeys(firstTwo);

        // Step 3: Wait for any dropdown <li> to appear (indicating DOM updated)
        By genericDropdownItem = By.xpath("//li");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(genericDropdownItem));
        } catch (TimeoutException e) {
            System.out.println("Dropdown list did not appear after sending: " + firstTwo);
            log.info("Dropdown list did not appear after sending: " + firstTwo);
        } catch (StaleElementReferenceException e){
            System.out.println("Stale element not found");
            log.info("Stale element");
        }

        // Step 4: Check if exact match is already visible
        WebDriverWait optionWait=new WebDriverWait(driver,Duration.ofSeconds(5));
        try{
            optionWait.ignoring(StaleElementReferenceException.class)
                    .until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        }catch(TimeoutException e){
            log.info("Dezired correct option not available yet");
        }
        //refind
        List<WebElement> possibleMatches = driver.findElements(optionLocator);
        for (WebElement match : possibleMatches) {
            try {
                if (match.isDisplayed() && match.getText().trim().equalsIgnoreCase(fullOptionText)) {
                    System.out.println("Desired option already present after typing two characters.");
                    log.info("Desired option already present after typing two characters.");
                    return; // Let selectByClickingShowMore() handle click
                }
            }catch(StaleElementReferenceException ignore){

            }
        }

        // Step 5: If not found, let your show-more logic deal with it
        System.out.println("Desired option NOT visible — will attempt show more scrolling.");
    }


    //new
    public void clickAndClearTab(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        waitTillElementisVisibleorclickable(element);
        element.click();
        element.clear();
        System.out.println("click and clear done");
        log.info("click and clear done");
    }

    //new
   /* public void selectByClickingShowMore(By option, By showmoreTab) throws InterruptedException {
        int max=20;
        int clicks=0;
        while (clicks < max) {
            List<WebElement> matchOptions =driver.findElements(option);
            if (!matchOptions.isEmpty() && matchOptions.get(0).isDisplayed()) {
                WebElement target=driver.findElement(option); //new line
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",target*//*matchOptions.get(0)*//*);
                Thread.sleep(500);
                waitTillElementisVisibleorclickable(target*//*matchOptions.get(0)*//*);
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();",target*//*matchOptions.get(0)*//*);
              *//* matchOptions.get(0).click();
               Thread.sleep(500);*//*
               log.info("if implemented"+target*//*matchOptions.get(0)*//*);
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

    }*/

    //latest
    public void selectByClickingShowMore(By option, By showmoreTab) {
        int max = 200;
        int clicks = 0;

        while (clicks < max) {
            try {
                // Only consider VISIBLE matches
                List<WebElement> matchOptions = driver.findElements(option);
                WebElement visibleMatch = null;
                for (WebElement m : matchOptions) {
                    try {
                        if (m.isDisplayed()) {
                            visibleMatch = m;
                            break;
                        }
                    } catch (StaleElementReferenceException ignore) {}
                }

                if (visibleMatch != null) {
                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].scrollIntoView({block:'center'});", visibleMatch
                    );
                    new WebDriverWait(driver, Duration.ofSeconds(5))
                            .until(ExpectedConditions.elementToBeClickable(visibleMatch));
                    ((JavascriptExecutor) driver).executeScript(
                            "arguments[0].click();", visibleMatch
                    );
                    log.info("Clicked on: " + option);
                    return;
                }

                // No visible match — click Show More
                List<WebElement> showMoreElements = driver.findElements(showmoreTab);
                boolean clicked = false;
                for (WebElement sm : showMoreElements) {
                    if (sm.isDisplayed()) {
                        int itemCountBefore = driver.findElements(By.xpath("//li")).size();

                        WebElement parentDiv = sm.findElement(By.xpath("./.."));
                        ((JavascriptExecutor) driver).executeScript(
                                "arguments[0].style.cursor = 'pointer';", parentDiv
                        );

                        new Actions(driver).moveToElement(sm).perform();

                        ((JavascriptExecutor) driver).executeScript(
                                "var evt = new MouseEvent('mousedown', {bubbles:true, cancelable:true});" +
                                        "arguments[0].dispatchEvent(evt);" +
                                        "var evt2 = new MouseEvent('mouseup', {bubbles:true, cancelable:true});" +
                                        "arguments[0].dispatchEvent(evt2);" +
                                        "arguments[0].click();",
                                sm
                        );

                        new WebDriverWait(driver, Duration.ofSeconds(10))
                                .until(d -> d.findElements(By.xpath("//li")).size() > itemCountBefore);

                        clicks++;
                        clicked = true;
                        log.info("Show More clicked. Attempt: " + clicks);
                        break;
                    }
                }

                if (!clicked) {
                    log.info("Show More not visible or not found");
                    break;
                }

            } catch (StaleElementReferenceException e) {
                log.info("Stale element, retrying...");
                clicks++;
            } catch (TimeoutException e) {
                log.info("Timeout waiting, retrying...");
                clicks++;
            }
        }

        throw new NoSuchElementException("Option not found after " + max + " attempts: " + option);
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
        wait.until(ExpectedConditions.numberOfWindowsToBe(total));
    /*    wait.until(driver->driver.getWindowHandles().size()==total);*/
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
    public void specificWindowTitled(String windowTitle){
        driver.switchTo().window(windowTitle);
    }

    public String getCurrentWindowName(){
       return driver.getTitle();
    }
    public void maximizeWindow(){
        driver.manage().window().maximize();
    }

    public static String takeScreenshot(WebDriver driver,String scenarioName){
        TakesScreenshot ts=(TakesScreenshot) driver;
        File src=ts.getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_Hhmmss").format(new Date());
        String fileName = scenarioName + "_" + timestamp + ".png";
        File dest = new File("target/screenshots/"+fileName);
        dest.getParentFile().mkdirs();
        try{
            Files.copy(src.toPath(), dest.toPath(), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Screenshot saved to: "+dest.getAbsolutePath());
        }catch (IOException e){
            e.printStackTrace();
        }
     /* return dest.getAbsolutePath();*/
        return "target/screenshots/"+fileName;
    }

    public static void clearScreenshotFolder(){
        File folder= new File("target/screenshots");
        if(folder.exists() && folder.isDirectory()){
            for (File file : folder.listFiles()){
                if (!file.isDirectory()){
                    file.delete();
                }
            }
            System.out.println("Old screen shorts deleted");
        }
    }
    public void deleteOldExtentReport() {
        File reportFile = new File("target/extentreports/extent-report.html");
        if (reportFile.exists()) {
            reportFile.delete();
            System.out.println("Old Extent report deleted.");
        }
    }
   public void doubleClick(WebElement element){
       Actions actions = new Actions(driver);
       actions.doubleClick(element).perform();
   }

    public void switchToLatestWindow() {
        Set<String> windowHandles = driver.getWindowHandles();
        String lastHandle = windowHandles.toArray(new String[0])[windowHandles.size() - 1];
        driver.switchTo().window(lastHandle);
        log.info("Switched to the latest opened window");
    }
    public boolean acceptalertIfPresent(int timeoutInSeconds){

        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());
            log.warn("Alert found with text: " + alert.getText());
            alert.accept();
            return true;
        } catch (TimeoutException e) {
            log.info("No alert found, continuing execution...");
            return false;
        }
    }
    public boolean isDisplayed(By by){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
           return element.isDisplayed();

        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }

    public boolean isDisplayedquick(By by){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
            return element.isDisplayed();

        } catch (TimeoutException | NoSuchElementException e) {
            return false;
        }
    }
    public By parseLocator(String spec){
        String[] parts=spec.split(":",2);
        if(parts.length !=2){
            throw new IllegalArgumentException("Bad locator spec please use valid  key:value pair "+spec);
        }
        String kind =parts[0].trim().toLowerCase();
        String val=parts[1].trim();

        switch(kind){
            case "css":
                return By.cssSelector(val);
            case "xpath":
                return By.xpath(val);
            case "id":
                return By.id(val);
            case "name":
                return By.name(val);
            case "class":
                return By.className(val);
            case "text":
                return By.xpath("//*[text()='"+val+"']");
            default:
                throw new IllegalArgumentException("Unsupported locator "+kind);

        }
    }
}
