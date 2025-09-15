package conceptmain.pages;

import conceptmain.utilities.AFPUtilities;
import conceptmain.utilities.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AFPPreapprivals extends AFPUtilities {
    WebDriver edgedriver;
    public AFPPreapprivals(WebDriver driver) {
        this.edgedriver=driver;
        PageFactory.initElements(driver, this);
    }


    By catagoryLocator= By.cssSelector("#ddlCategory_selectId > span");
    public void clickOnCatagory(){
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement catagory=wait.until(ExpectedConditions.elementToBeClickable(catagoryLocator));
        catagory.click();
    }

    public void clickOnOption(String string){
        By optionLocator=By.xpath("//*[@class='k-list-item-text'][text()='"+string+"']");
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement option=wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
    }

    By subCatagoryTablocatpr=By.cssSelector("#ddlSubCategory_selectId > span");
    public void clickOnSubCatagoryTab(){
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement subCatagoryTab=wait.until(ExpectedConditions.elementToBeClickable(subCatagoryTablocatpr));
        subCatagoryTab.click();
    }

    public void clickSubCatagoryOption(String string){
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement subOption= wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@class='k-list-item-text'][text()='"+string+"']")));
        subOption.click();
    }

    public void clickOnFilterIcon(){
        WebElement WOIDFilter= edgedriver.findElement(By.xpath("//*[@title='WO ID column filter menu settings']//span"));
        WOIDFilter.click();
    }

    By containsInputTabLocator=By.xpath("//div[@class='k-filter-menu-container']//span[2]//input");
    public void clickOnContainsInputTabandEnterWOID(){
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement containsTabInput=wait.until(ExpectedConditions.elementToBeClickable(containsInputTabLocator));
        Actions actions=new Actions(edgedriver);
        actions.moveToElement(containsTabInput).click().perform();
        String WOFullNAme=TestContext.getWorkOrderName();
        String WorkOrderID=TestContext.getWorkOrderName().split("-")[0];
        System.out.println(WorkOrderID.trim());
        containsTabInput.sendKeys(WorkOrderID.trim());
    }
    By filterButtonLocator=By.xpath("//*[@class='telerik-blazor k-button k-button-solid k-rounded-md k-button-rectangle k-button-md k-button-solid-primary']/span");
    public void clickOnFilterButton(){
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement filterButton=wait.until(ExpectedConditions.elementToBeClickable(filterButtonLocator));
        filterButton.click();
    }

    public String verifyPagetitle(){
       String actual= edgedriver.getTitle();
       return actual;
    }


    public String verifyIntendedWOAppear(){
        String WorkOrderID= TestContext.getWorkOrderName().split("-")[0];
        String WOID=WorkOrderID.trim();
        By filteredWOIDTablocator = By.xpath("//*[text()='"+WOID+"']");
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement filterWoIDNameFromWOIDTab = wait.until(ExpectedConditions.visibilityOfElementLocated(filteredWOIDTablocator));
        String filteredName=filterWoIDNameFromWOIDTab.getText();
        return filteredName;
    }

}
