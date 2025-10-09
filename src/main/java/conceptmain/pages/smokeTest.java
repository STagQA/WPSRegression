package conceptmain.pages;

import conceptmain.propertyreader.PropertyReader;
import conceptmain.utilities.AFPUtilities;
import conceptmain.utilities.Utilities;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class smokeTest extends Utilities {
    public smokeTest() {
        PageFactory.initElements(driver, this);

    }
    AFPUtilities afpu=new AFPUtilities();


    public void getdrivercurrentURL(){
        String actualURL=driver.getCurrentUrl();
        System.out.println(actualURL);
        boolean contains=actualURL.contains("https:");
        System.out.println(contains);
    }
    public String fetchcookies(){
     Set<Cookie> all_cookies=driver.manage().getCookies();
        log.info((all_cookies.toString()));
        String dc = (String)((JavascriptExecutor) driver).executeScript("return document.cookie;");
        log.info("document.cookie = " + dc);
        return dc;
    }
    public String getTitile(){
        String title= driver.getTitle();
        return title;
    }

    public void logOutFromProfile(String string){
        WebElement logout=driver.findElement(By.xpath("//a[contains(text(),'Log Out')]"));
        String href= logout.getAttribute("href");
        System.out.println(href);
        driver.navigate().to(href);
    }


    public String fetchMessgaeOfLogOutPage(String string){
        By messgaeLocator= By.xpath("//*[text()='"+string+"']");
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
       WebElement element= wait.until(ExpectedConditions.visibilityOfElementLocated(messgaeLocator));
       String actual=element.getText();
       return actual;

    }


    public String fetchleftPanelOption(){
        List<WebElement> options=driver.findElements(By.cssSelector(".fsiNavContentInner"));
        List<String> actual=options.stream()
                .map(element -> element.getText())
                .collect((Collectors.toList()));
        String actualtext=actual.toString();
        return actualtext;
    }

    @CacheLookup
    @FindBy(id="ctl00_ctl00_contentPlaceHolder_LoginButton")
    WebElement loginButton;


    public void loginAgain(){
        loginButton.click();
    }


    private final String id= PropertyReader.getInstance().getProperty("ConceptSupplierId");
    private final String password = PropertyReader.getInstance().getProperty("password");

    @CacheLookup
    @FindBy(id = "ctl00_contentPlaceHolder_loginControl_UserName")
    private WebElement idTab;

    @CacheLookup
    @FindBy(id="ctl00_contentPlaceHolder_loginControl_Password")
    private WebElement pass;

    @CacheLookup
    @FindBy(id="ctl00_contentPlaceHolder_loginControl_LoginButton")
    public WebElement signinButton;


    public void enterID(){
        idTab.sendKeys(id);
    }

    public void enter_password(){
        pass.sendKeys(password);

    }

    public void clickonSignInButton(){
        clickonElementsimple(signinButton);
    }

    public void filterWOfromMainFilter(String string) throws InterruptedException {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement inputtab = driver.findElement(By.id("ctl00_contentPlaceHolder_fsiGridTasks_innerGrid_ctl00_ctl02_ctl02_ctl03_listF_TASKS_TA_TASK_ID_10_Input"));
        js.executeScript("arguments[0].value='"+string+"';", inputtab);
        js.executeScript(
                "arguments[0].dispatchEvent(new Event('input',{bubbles: true}));" +
                        "arguments[0].dispatchEvent(new Event('change',{bubbles: true}));", inputtab
        );
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return jQuery.active == 0").equals(true));
        inputtab.sendKeys(Keys.ENTER);
       /* inputtab.sendKeys(Keys.TAB);*/
        waitTillProcessingIsGone();

    }
//    @CacheLookup
//    @FindBy(id="ctl00_contentPlaceHolder_fsiGridTasks_innerGrid_ctl00__0")
//    WebElement filteredWO;
    public boolean WOisDisplayed(String string){
        By filteredWO=By.xpath("//*[contains(text(),'"+string+"')]/ancestor::td//a[@id='ctl00_contentPlaceHolder_fsiGridTasks_innerGrid_ctl00_ctl04_gbcF_TASKS_TA_SEQ_7']");
        List<WebElement> elements=driver.findElements(filteredWO);
      /*  boolean result=driver.findElement(filteredWO).isDisplayed();*/
        return  !elements.isEmpty() && elements.get(0).isDisplayed();
    }

    public String fetchLeftPanelBottomOption() {
        List<WebElement> options = driver.findElements(By.cssSelector("#ctl00_FsiNavigator1_bottom"));
        List<String> actual = options.stream()
                .map(element -> element.getText())
                .collect((Collectors.toList()));
        String actualtext = actual.toString();
        return actualtext;
    }
    @CacheLookup
    @FindBy(css = "#ctl00_contentPlaceHolder_fsiGridTasks_innerGrid_ctl00_Header >thead >tr")
    WebElement filterBar;
    public String fetchFilterBarOptions(){
      List<WebElement> options= filterBar.findElements(By.tagName("th"));
      List<String> filteredText=options.stream()
              .map(f -> f.getText())
              .collect(Collectors.toList());
      String actualText=filteredText.toString();
      return actualText;
    }
    @CacheLookup
    @FindBy(id="ctl00_ToolbarEx_New")
    WebElement plusSignButton;
    public void  clickOnPlusSignButton(){
        plusSignButton.click();
    }

    public boolean newWOWindow() {
        String main = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(main)) {
                waitpageload(5);
                driver.switchTo().window(windowHandle);
                System.out.println(driver.getTitle());
                driver.manage().window().maximize();
            }}
        By locator=By.id("ctl00_ctl00_detailHeaderPlaceHolder_labelDisplayText");
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement newWOWindow = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return newWOWindow.isDisplayed();
        }catch(TimeoutException e) {
            //If element did not appear after waiting as well
            return false;
        }
    }

    @CacheLookup
    @FindBy(id="OpenWindows|Fsi.Concept.Tasks.Entities.F_TASKS.Common.New")
    WebElement advancedHelpDeskTab;
    public void clickonAdvancedHelpDeskTab(){
        advancedHelpDeskTab.click();
    }

    public void clickOnWO(String string) throws InterruptedException {
        By filteredWO=By.xpath("//*[contains(text(),'"+string+"')]/ancestor::td//a[@id='ctl00_contentPlaceHolder_fsiGridTasks_innerGrid_ctl00_ctl04_gbcF_TASKS_TA_SEQ_7']");
       /* By filteredWO=By.id("ctl00_contentPlaceHolder_fsiGridTasks_innerGrid_ctl00_ctl04_gbcF_TASKS_TA_SEQ_7");*/
       /* By filteredWO= By.xpath("//*[text()='"+string+"']");*/
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        WebElement filteredWOTab=wait.until(ExpectedConditions.elementToBeClickable(filteredWO));
        filteredWOTab.click();
        try {
            waitTillNumberOfWindowsAppear(2);
        }catch(TimeoutException e){
            log.error("Normal click does not happen,retrying....");
            WebElement retry=wait.until(ExpectedConditions.elementToBeClickable(filteredWOTab));
            new Actions(driver).moveToElement(retry).click().build().perform();
        }
       /* Actions actions=new Actions(driver);
        actions.moveToElement(filteredWOTab).click().build().perform();*/
        String mainwindow = driver.getWindowHandle();
        System.out.println(mainwindow);
        Set<String> allWindows = driver.getWindowHandles();
        System.out.println(allWindows);
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(mainwindow)) {
                driver.switchTo().window(windowHandle);
                driver.manage().window().maximize();
                waitpageload(3);
                break;
            }
        }
    }

    @FindBy(id = "ctl00_ctl00_detailHeaderPlaceHolder_labelDisplayText")
    WebElement WOName;
    public String returnWOName(){
        String name=WOName.getDomAttribute("value");
        return name;
    }

    @CacheLookup
    @FindBy(css = ".fsiNavContentInner")
    WebElement wholeleftpanelWOLocator;

    public String fetchWOLeftPanelOptions(){
        List<WebElement> leftpaneloptions=wholeleftpanelWOLocator.findElements(By.tagName("a"));
        List<String> filteredText=leftpaneloptions.stream()
                .map(f -> f.getText())
                .collect(Collectors.toList());
        String actualText=filteredText.toString();
        return actualText;

    }

    public void clickonLeftPanelWOOption(String string){
        By WOTabLocator=By.xpath("//div[@id='ctl00_FsiNavigator1_ctl106']//*[text()='"+string+"']");
      /*  By WOTabLocator=By.xpath("//a[@title='"+string+"' and @id='Fsi.Concept.Tasks.Entities.F_TASKS.Common.ViewItems']");*/
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement WOTab = wait.until(ExpectedConditions.elementToBeClickable(WOTabLocator));
        WOTab.click();

    }

    public void clickOnSupplierleftPanelOption(String string){
        By WOTabLocator=By.xpath("//*[@id='ctl00_FsiNavigator1_ctl37']//*[text()='"+string+"']");
        /*  By WOTabLocator=By.xpath("//a[@title='"+string+"' and @id='Fsi.Concept.Tasks.Entities.F_TASKS.Common.ViewItems']");*/
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        WebElement WOTab = wait.until(ExpectedConditions.elementToBeClickable(WOTabLocator));
        WOTab.click();
    }

  public void clickonHistoryToggle(){
      By historyToggleLocator = By.xpath("//a[contains(@class,'historyToggleButton')]");
      WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
      WebElement historyToggle = wait.until(ExpectedConditions.elementToBeClickable(historyToggleLocator));
      historyToggle.click();
  }

  public boolean WorkOrdersIsDisplayd(){
        By locator=By.cssSelector("#ctl00_FillLayoutPanelContent");
        return isDisplayed(locator);
  }

  public void verifyAndSwitchToNewWindow(){
        waitTillNumberOfWindowsAppear(2);
        switchDriverToNewWindow("\n" +
                "\tNew Entity");
  }



}
