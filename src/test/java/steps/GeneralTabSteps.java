package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class GeneralTabSteps {
    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    newLognotesPage nlp = new newLognotesPage();
    GeneralTabPage gp=new GeneralTabPage();

    static {
        log = LogManager.getLogger(GeneralTabSteps.class);
    }
    @And("User click on GeneralTab")
    public void userClickOnGeneralTab() throws InterruptedException {
        ut.waitTillProcessingIsGone();
        /*Thread.sleep(5000);*/
        ut.getallWindoeNames();
        wom.clickOnGeneralTab();
        log.info("USER CLICK ON GENERAT TAB");
    }

    @And("User click on WO Status tab and clear it")
    public void userClickOnWOStatusTabAndClearIt() throws InterruptedException {
        Thread.sleep(500);
        gp.clearWOStatusTab();
        gp.clickWOStatusTab();

    }

    @And("User select option as {string}")
    public void userSelectOptionAs(String status) throws InterruptedException {
       gp.setWoStatus(status);

    }

    @Then("Click On Mark Work Order As Complete")
    public void clickOnMarkWorkOrderAsComplete() throws InterruptedException {
        ut.waitTillProcessingIsGone();
        gp.clickOnMarkWOAsCompleteButton();
        System.out.println("wo status completed");
        ut.waitTillProcessingIsGone();
        ut.waitpageload(2);
        System.out.println("wait complete");
        ut.waitTillProcessingIsGone();
        Thread.sleep(500);
    }

    @And("Verify status as {string}")
    public void verifyStatusAs(String status) {
        String actual=gp.fetchWOStatus();
        System.out.println(actual);
    }

    @And("User click on save button of General tab")
    public void userClickOnSaveButtonOfGeneralTab() throws InterruptedException {
        ut.waitTillProcessingIsGone();
        Thread.sleep(500);
        gp.clickOnSaveButton();
        ut.waitTillProcessingIsGone();
        if(gp.popUpMessageAppear()){
            System.out.println("pop up appear");
            log.info("pop up appear");
            wom.clickonlogNotesTab();
            wom.clickOnGeneralTab();

        }else{
            System.out.println("Pop up does not appear");
            log.info("Wo complete pop up does not appear");
        }
    }


    @And("User checkValidation message appears")
    public void userCheckValidationMessageAppears() {
        if(gp.popUpMessageAppear()){
            System.out.println("pop up appear");
            log.info("pop up appear");
            wom.clickonlogNotesTab();
            wom.clickOnGeneralTab();

        }else{
            System.out.println("Pop up does not appear");
            log.info("Wo complete pop up does not appear");
        }


    }

    @And("User set WO status as {string}")
    public void userSetWOStatusAs(String status) throws InterruptedException {
        ut.waitTillProcessingIsGone();
        gp.clearWOStatusTab();
        gp.clickWOStatusTab();
        gp.setWoStatus(status);
        ut.waitTillProcessingIsGone();
       /* Thread.sleep(500);*/
        gp.clickOnSaveButton();
        if(gp.popUpMessageAppear()){
            System.out.println("pop up appear");
            log.info("pop up appear");
            wom.clickonlogNotesTab();
            wom.clickOnGeneralTab();

        }else{
            System.out.println("Pop up does not appear");
            log.info("Wo complete pop up does not appear");
        }
        ut.waitTillProcessingIsGone();

    }
    @And("User set service type as {string}")
    public void userSetServiceTypeAs(String servType) throws InterruptedException {
        ut.waitTillProcessingIsGone();
        wom.setServiceType(servType);
        ut.waitTillProcessingIsGone();
        Thread.sleep(500);
        gp.clickOnSaveButton();
        if(gp.popUpMessageAppear()){
            System.out.println("pop up appear");
            log.info("pop up appear");
            wom.clickonlogNotesTab();
            wom.clickOnGeneralTab();

        }else{
            System.out.println("Pop up does not appear");
            log.info("Wo complete pop up does not appear");
        }
        ut.waitTillProcessingIsGone();
        log.info("USer set service type as :"+servType);
    }
}
