package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Set;

import static conceptmain.pages.WOManagementPage.WOContext.getSavedWOurl;

public class WOManagementPage extends Utilities {
    public WOManagementPage() {
        PageFactory.initElements(driver, this);

    }
    public static final Logger log;

    static {
        log = LogManager.getLogger(WOManagementPage.class);
    }



    @FindBy(id = "ctl00_FsiNavigator1_panelBar_i3")
    private WebElement workOrderManagementTab;


    @FindBy(xpath = "//*[text()='Advanced Helpdesk']")
    private WebElement advancedHelpdeskTab;
    public void clickOnworkOrderManagementTab() {
        clickonElementsimple(workOrderManagementTab);
    }
    public void clickOnAdvancedHelpdeskTab() {
        clickonElementsimple(advancedHelpdeskTab);

    }

    public String expectedTextofadvancedHelpdeskTab() {
        waitTillElementisVisibleorclickable(advancedHelpdeskTab);
        return fetchText(advancedHelpdeskTab);
    }

    //This class saves the url into file
    public static class WOContext {
        private static String FILE_PATH = "src/main/java/conceptmain/WOurl/url.txt";

        public static String getSavedWOurl() {
            try {
                return new String(Files.readAllBytes(Paths.get(FILE_PATH)));
            } catch (IOException e) {
                return null;
            }
        }

        public static void setSavedWOurl(String url) {
            try (FileWriter writer = new FileWriter(FILE_PATH)) {
                writer.write(url);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteProblem_comboBox_Input")
    WebElement problemTypeTab;
    public void fillProblemType(String problemTypeOption) throws InterruptedException {
        clickAndClearTab(problemTypeTab);
        By WOshowMoreID=By.id("ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteProblem_comboBox_MoreResultsBox");
        By selectProblemFromOption=By.xpath("//*[contains(text(),'"+problemTypeOption+"')]");
        selectByClickingShowMore(selectProblemFromOption,WOshowMoreID);

    }


    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteContract_comboBox_Input")
    WebElement contractTab;


    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteBuilding_comboBox_Input")
    WebElement buildingTab;


    @FindBy(id= "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLocation_comboBox_Input")
    WebElement locationTab;


    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_autoCompleteCallerSource_comboBox_Input")
    WebElement sourceTab;
    public void fillSourceType(String sourceTypeOptions) throws InterruptedException {
        clickAndClearTab(sourceTab);
        By selectSourceFromOption=By.xpath("//li[text()='"+sourceTypeOptions+"']");
        By WOshowMoreID=By.id("ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteProblem_comboBox_MoreResultsBox");
        selectByClickingShowMore(selectSourceFromOption,WOshowMoreID);
    }

    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteDiscipline_comboBox_Input")
    WebElement disciplineTab;
    public void fillDisciplineTab(String disciplineOption) throws InterruptedException {
        disciplineTab.click();
        disciplineTab.sendKeys(Keys.BACK_SPACE);
        By selectSourceFromOption=By.xpath("//li[text()='"+disciplineOption+"']");
        By WOshowMoreID=By.id("ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteProblem_comboBox_MoreResultsBox");
        selectByClickingShowMore(selectSourceFromOption,WOshowMoreID);

    }

    @FindBy(css = "#ctl00_ctl00_ToolbarEx > div > div:nth-child(1) > div > div > div.x-button.x-button-main > a > span")
    WebElement saveWOButton;
    public void clickonsavebutton(){
        saveWOButton.click();
    }

    @FindBy(xpath = "//*[@id='ctl00_ctl00_ctl31_container']")
    WebElement duplicateWoDialogueBox;


    @FindBy(id = "ctl00_ctl00_ctl31_ctl04")
    WebElement saveDuplicateWOButton;


    @FindBy(id="ctl00_ctl00_contentPlaceHolderRoot_contentPlaceHolder_F_TASKSEditor_ctl00_FsiEnumDropDownListServType")
    WebElement serviceTypeTab;
    public void setServiceType(String servType){
        serviceTypeTab.click();
        Select select = new Select(serviceTypeTab);
        select.selectByVisibleText(servType);
    }

    public void generateWorkOrder(boolean answer,String problemTypeOption,String contractTypeOptions,String buildingTypeOptions,String locationTypeOptions,String sourceTypeOptions) throws InterruptedException {
        String main = driver.getWindowHandle();
        By WOshowMoreID=By.xpath("//div[@id='ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteBuilding_comboBox_MoreResultsBox']");
        if (answer) {
            clickOnAdvancedHelpdeskTab();
            log.info("CLICKED ON ADVANCED HELPDESK");
            waitpageload(2);
            System.out.println(main);
            Set<String> allWindows = driver.getWindowHandles();
            System.out.println(allWindows);
            for (String windowHandle : allWindows) {
                if (!windowHandle.equals(main)) {
                   /* Thread.sleep(5000);*/
                    waitpageload(5);
                    driver.switchTo().window(windowHandle);
                    driver.manage().window().maximize();
                   /* ((JavascriptExecutor) driver).executeScript("document.body.style.zoom='90%';");*/

//                    problem type stuff
                    clickAndClearTab(problemTypeTab);
                    /*sendFirstTwoChar(problemTypeTab,problemTypeOption);*/
                    By selectProblemFromOption=By.xpath("//li[text()='"+problemTypeOption+"']");
                    typeFirstFiveCharsAndBeginDropdownSearch(problemTypeTab,problemTypeOption,selectProblemFromOption,WOshowMoreID);
                    selectByClickingShowMore(selectProblemFromOption,WOshowMoreID);
                   /* problemTypeTab.sendKeys(Keys.ENTER);*/


//                    clickAndClearTab(contractTab);
                   /* sendFirstTwoChar(contractTab,contractTypeOptions);*/
//                    By selectContractFromOption=By.xpath("//li[text()='"+contractTypeOptions+"']");
//                    typeFirstTwoCharsAndBeginDropdownSearch(contractTab,contractTypeOptions,selectContractFromOption,WOshowMoreID);
//                    selectByClickingShowMore(selectContractFromOption,WOshowMoreID);

                    clickAndClearTab(buildingTab);
//                    buildingTab.sendKeys(buildingTypeOptions);
                    /*sendFirstTwoChar(buildingTab,buildingTypeOptions);*/
                    By selectBuildingFromOption=By.xpath("//li[text()='"+buildingTypeOptions+"']");
                    //enter first five for building only
                    typeFirstFiveCharsAndBeginDropdownSearch(buildingTab,buildingTypeOptions,selectBuildingFromOption,WOshowMoreID);
                    selectByClickingShowMore(selectBuildingFromOption,WOshowMoreID);
                   /* ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", sourceTab);
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click()",sourceTab);
                     sourceTab.clear();*/


                    clickAndClearTab(sourceTab);
                  /*  sendFirstTwoChar(sourceTab,sourceTypeOptions);*/
                    By selectSourceFromOption=By.xpath("//li[text()='"+sourceTypeOptions+"']");
                    typeFirstFiveCharsAndBeginDropdownSearch(sourceTab,sourceTypeOptions,selectSourceFromOption,WOshowMoreID);
                    selectByClickingShowMore(selectSourceFromOption,WOshowMoreID);

                    clickAndClearTab(locationTab);
                    //new
                    By selectLocationFromOption=By.xpath("//li[text()='"+locationTypeOptions+"']");
                    selectByClickingShowMore(selectLocationFromOption,WOshowMoreID);
                    //end
                    /*WebElement  selectLocationFromOption= driver.findElement(By.xpath("//*[contains(text(),'" +locationTypeOptions+ "')]"));
                   *//* selectByClickingShowMore(selectLocationFromOption,WOshowMoreID);*//*
                    clickUsingJavaScript(selectLocationFromOption);*/
                    Thread.sleep(500);
//                    Select select = new Select(serviceTypeTab);
//                    select.selectByVisibleText(servType);
                   /* selectByClickingShowMore(selectSourceFromOption,WOshowMoreID);*/
                    saveWOButton.click();
                    Thread.sleep(5000);
                    try {
                        boolean duplicateWOBox = duplicateWoDialogueBox.isDisplayed();
                        if (duplicateWOBox) {
                            clickUsingJavaScript(saveDuplicateWOButton);
                            log.info("Duplicate Wo created");
                        }
                    } catch (NoSuchElementException e) {
                        log.info("Duplicate WO has not been created");
                    }
                    driver.manage().timeouts().implicitlyWait(Duration.ofMillis(5000));
                    String currenturl = driver.getCurrentUrl();
                    WOContext.setSavedWOurl(currenturl);
                    System.out.println("new work order generated");
                    break;

                }

            }

        } else {
            log.info(getSavedWOurl());
            System.out.println(getSavedWOurl());
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.open(arguments[0])", getSavedWOurl());
            Set<String> windows = driver.getWindowHandles();
            for (String window : windows) {
                if (!window.equals(main)) {
                    driver.switchTo().window(window);
                    break;
                }
            }
            waitpageload(2);
            System.out.println("old link open");

        }

    }


    @FindBy(id = "ctl00_ctl00_detailHeaderPlaceHolder_labelDisplayText")
    WebElement WOName;
    public String returnWOName(){
        String name=WOName.getDomAttribute("value");
        return name;
    }

   /* @FindBy(id = "Fsi.Concept.Tasks.Entities.F_TASKS.Common.Events")
    WebElement logNotesTab;*/
    By lognoteTab=By.id("Fsi.Concept.Tasks.Entities.F_TASKS.Common.Events");
    public void clickonlogNotesTab(){
        waitTillElementCLickableByAndClick(lognoteTab);
        log.info("CLICKED ON LOGNOTES TAB");
    }


    @FindBy(id= "Fsi.Concept.Tasks.Entities.F_TASKS.Common.IssuedQuotes")
    WebElement issuedQuotesTab;
    public void clickonIssuedQuotes(){
        issuedQuotesTab.click();
    }
    public void driverswitchToQuotePage(){
        Set<String> allpages=driver.getWindowHandles();
        System.out.println(allpages);
        for (String window:allpages){
            System.out.println(driver.switchTo().window(window).getTitle());
            if (driver.getTitle().contains("New Entity")){
                driver.switchTo().window(window);
                break;
            }

        }
        System.out.println(driver.getTitle());
    }


   /* @FindBy(id="Fsi.Concept.Tasks.Entities.F_TASKS.Common.Edit")
    WebElement generalTab;*/
    By generalTab=By.id("Fsi.Concept.Tasks.Entities.F_TASKS.Common.Edit");
    public void clickOnGeneralTab(){

        System.out.println(driver.getTitle());
        waitTillElementCLickableByAndClick(generalTab);
        log.info("CLICKED ON GENERAL TAB");
      /*  waitTillElementisVisibleorclickable(generalTab);
        generalTab.click();*/
    }

    @FindBy(id = "Fsi.Concept.Documents.Entities.DocumentAssignment.Common.ViewItems")
    WebElement documentsTab;
    public void clickOnDocumentsTab(){
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",documentsTab);
        documentsTab.click();
        log.info("CLICKED ON DOCUMENTS TAB");
    }

    @FindBy(id="Fsi.Concept.Tasks.Entities.F_TASKS.Common.Financial")
    WebElement financialsTab;
    public void clickOnFInancialsTab(){
        financialsTab.click();
        log.info("CLICKED ON FINANCIALS TB");
    }

  /*  @FindBy(id="Fsi.Concept.Tasks.Entities.F_TASKS.Common.AssociateTasks")
    WebElement associateWorkOrders;*/
    By associateWorkOrdersBy=By.id("Fsi.Concept.Tasks.Entities.F_TASKS.Common.AssociateTasks");
    public void clickOnAssociateWorkOrdersTab(){
        waitTillElementCLickableByAndClick(associateWorkOrdersBy);
    }
    public void checkOnDuplicateWorkOrder() throws InterruptedException {
        System.out.println("check duplicate executed");
        waitTillProcessingIsGone();
        waitpageload(5);
        try {
            waitTillElementisVisibleorclickable(duplicateWoDialogueBox);
            boolean duplicateWOBox = duplicateWoDialogueBox.isDisplayed();
            if (duplicateWOBox) {
                saveDuplicateWOButton.click();
                /*clickUsingJavaScript(saveDuplicateWOButton);*/
                log.info("DUPLICATE WO CREATED");
            }
        } catch (NoSuchElementException e) {
            log.info("DUPLICATE WO HAS BEEN CREATED");
        }catch (TimeoutException e){
            log.error("TIMEOUT WHILE FINDING DUPLICATE WO DIALOGUE BOX");
        }
    }
}
