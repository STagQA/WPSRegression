package conceptmain.pages;

import conceptmain.utilities.AssociatedtestContext;
import conceptmain.utilities.TestContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AFPSubmitPage {
    WebDriver edgedriver;
    public AFPSubmitPage(WebDriver driver) {
        this.edgedriver=driver;
        PageFactory.initElements(driver, this);
    }
    public String fetchTitle(){
       /* By titlelocator=By.xpath("//*[contains(text(),'Submit AFP')]");
        WebDriverWait wait=new WebDriverWait(edgedriver,Duration.ofSeconds(10));
        WebElement title=wait.until(ExpectedConditions.visibilityOfElementLocated(titlelocator));
        String actual=title.getText();*/
        String actual= edgedriver.getTitle();
        return actual;
    }
    By contactGroupIDLocator = By.cssSelector("#ddlConceptGroupIDCategory_selectId > span");
    public void clickonContactGroupIDTab(){
        WebDriverWait wait = new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement option =wait.until(ExpectedConditions.elementToBeClickable(contactGroupIDLocator));
        System.out.println(option.getText());
        option.click();
    }
    public void clickOnOption(String string){
        By bcontractoption = By.xpath("//*[@class='k-list-item-text'][text()='"+string+"']");
        WebDriverWait wait = new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement option =wait.until(ExpectedConditions.elementToBeClickable(bcontractoption));
        System.out.println(option.getText());
        option.click();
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
        String WOFullNAme= AssociatedtestContext.getWorkOrderName();
        String WorkOrderID=AssociatedtestContext.getWorkOrderName().split("-")[0];
        System.out.println(WorkOrderID.trim());
        containsTabInput.sendKeys(WorkOrderID.trim());
    }
    By filterButtonLocator=By.xpath("//*[@class='telerik-blazor k-button k-button-solid k-rounded-md k-button-rectangle k-button-md k-button-solid-primary']/span");
    public void clickOnFilterButton(){
        WebDriverWait wait=new WebDriverWait(edgedriver, Duration.ofSeconds(10));
        WebElement filterButton=wait.until(ExpectedConditions.elementToBeClickable(filterButtonLocator));
        filterButton.click();
    }

}
