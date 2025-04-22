package conceptmain.pages;

import conceptmain.utilities.Utilities;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Objects;
import java.util.Set;

import static conceptmain.pages.WOManagementPage.WOContext.getSavedWOurl;

public class WOManagementPage extends Utilities {
    public WOManagementPage() {
        PageFactory.initElements(driver, this);

    }

    @CacheLookup
    @FindBy(id = "ctl00_FsiNavigator1_panelBar_i3")
    private WebElement workOrderManagementTab;

    @CacheLookup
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

    @CacheLookup
    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteProblem_comboBox_Input")
    WebElement problemTypeTab;

    @CacheLookup
    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteContract_comboBox_Input")
    WebElement contractTab;

    @CacheLookup
    @FindBy(id = "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteBuilding_comboBox_Input")
    WebElement buildingTab;

    @CacheLookup
    @FindBy(id= "ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteLocation_comboBox_Input")
    WebElement locationTab;



    public void generateWorkOrder(boolean answer,String problemTypeOption,String contractTypeOptions,String buildingTypeOptions,String locationTypeOptions) throws InterruptedException {
        By WOshowMoreID=By.id("ctl00_ctl00_contentPlaceHolderRoot_TaskSelectorsPlaceHolder_ctl00_autoCompleteProblem_comboBox_MoreResultsBox");
        if (answer) {
            String main = driver.getWindowHandle();
            clickOnAdvancedHelpdeskTab();
            waitpageload(2);
            System.out.println(main);
            Set<String> allWindows = driver.getWindowHandles();
            System.out.println(allWindows);
            for (String windowHandle : allWindows) {
                if (!windowHandle.equals(main)) {
                    Thread.sleep(5000);
                    waitpageload(5);
                    driver.switchTo().window(windowHandle);
                    driver.manage().window().maximize();
                    clickAndClearTab(problemTypeTab);
                    By selectProblemFromOption=By.xpath("//*[contains(text(),'"+problemTypeOption+"')]");
                    selectByClickingShowMore(selectProblemFromOption,WOshowMoreID);
                    problemTypeTab.sendKeys(Keys.ENTER);
                    clickAndClearTab(contractTab);
                    By selectContractFromOption=By.xpath("//*[contains(text(),'"+contractTypeOptions+"')]");
                    selectByClickingShowMore(selectContractFromOption,WOshowMoreID);
                    clickAndClearTab(buildingTab);
                    By selectBuildingFromOption=By.xpath("//*[contains(text(),'"+buildingTypeOptions+"')]");
                    selectByClickingShowMore(selectBuildingFromOption,WOshowMoreID);
                    clickAndClearTab(locationTab);
                    By selectLocationFromOption=By.xpath("//*[contains(text(),'"+locationTypeOptions+"')]");

                    /*
                    clickAndClearTab(contractTab);
                    WebElement contractTabOptions=driver.findElement(By.xpath("//*[contains(text(),'"+contractTabOption+"')]"));
                    contractTabOptions.click();
                    Thread.sleep(500);*/
                   /* String currenturl = driver.getCurrentUrl();
                    WOContext.setSavedWOurl(currenturl);
                    System.out.println("new work order generated");
                    break;*/
                }

            }

        } else {
            System.out.println(getSavedWOurl());
            driver.get(getSavedWOurl());
            waitpageload(2);
            System.out.println("old link open");
        }

    }

    //Logic finishes over here
}
