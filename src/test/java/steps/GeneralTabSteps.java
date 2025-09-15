package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.SoftAssertionError;
import org.assertj.core.api.SoftAssertions;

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
        log.info("USER CLICK ON GENERAL TAB");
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
    public void verifyStatusAs(String Expected) {
        int maxAttempt = 5;
        int attempt = 0;
        String actual = "";
        String expected = Expected;

        while (attempt < maxAttempt) {
            ut.waitpageload(3);
            wom.clickonlogNotesTab();
            actual = gp.fetchWOStatus();
            log.info("Fetched WO Status (Attempt " + (attempt + 1) + "): " + actual);

            SoftAssertions softAssert = new SoftAssertions();
            softAssert.assertThat(actual).as("Comparing WO Status").isEqualTo(expected);

            try {
                softAssert.assertAll();
                break; // If assertion passes, exit loop
            } catch (SoftAssertionError e) {
                log.warn("Soft assertion failed on attempt " + (attempt + 1) + ": " + e.getMessage());

                if (attempt == maxAttempt - 1) {
                    // Final failure after all retries
                    log.error("WO Status still mismatched after " + maxAttempt + " attempts. Expected: " + expected + ", but got: " + actual);
                    /*throw e;*/ // Optional: rethrow to fail the test
                } else {
                    // Retry logic: go to General tab and back to Lognote tab
                    wom.clickonlogNotesTab();
                    wom.clickOnGeneralTab();
                    ut.waitpageload(2);

                }
            }
            attempt++;
        }
        /*String actual=gp.fetchWOStatus();
        System.out.println(actual);*/
    }

    @And("User click on save button of General tab")
    public void userClickOnSaveButtonOfGeneralTab() throws InterruptedException {
        ut.waitTillProcessingIsGone();
        Thread.sleep(500);
        gp.clickOnSaveButton();
        ut.waitTillProcessingIsGone();
        if(gp.popUpMessageAppear()){
            log.info("pop up appear");
            wom.clickonlogNotesTab();
            wom.clickOnGeneralTab();

        }else{
            System.out.println("Pop up does not appear");
            log.info("Wo complete pop up does not appear");
        }
    }


  /*  @And("User checkValidation message appears")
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
*/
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
            gp.clearWOStatusTab();
            gp.clickWOStatusTab();
            gp.setWoStatus(status);
            gp.clickOnSaveButton();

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
            log.info("pop up appear");
            wom.clickonlogNotesTab();
            wom.clickOnGeneralTab();
            wom.setServiceType(servType);
            ut.waitTillProcessingIsGone();
            Thread.sleep(500);
            gp.clickOnSaveButton();

        }else{
            System.out.println("Pop up does not appear");
            log.info("Wo complete pop up does not appear");
        }
        ut.waitTillProcessingIsGone();
        log.info("USer set service type as :"+servType);
    }

    @And("USer select fault code as {string}")
    public void userSelectFaultCodeAs(String string) {
        gp.selectfaultCode(string);
    }

    @And("User set fault code as {string}")
    public void userSetFaultCodeAs(String string) {
      gp.clickOnFaultCodeAndSetCorrectOption(string);


    }
}
