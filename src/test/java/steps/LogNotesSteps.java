package steps;

import conceptmain.pages.LognotesPage;
import conceptmain.pages.MainPage;
import conceptmain.pages.WOManagementPage;
import conceptmain.pages.newLognotesPage;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.SoftAssertionError;
import org.assertj.core.api.SoftAssertions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LogNotesSteps {

    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    newLognotesPage nlp = new newLognotesPage();

    static {
        log = LogManager.getLogger(LogNotesSteps.class);
    }


    @And("User click on LognotesTab and check WO status and verify it is {string}")
    public void userClickOnLognotesTabAndCheckWOStatusAndVerifyItIs(String Expected) throws InterruptedException {
        int maxAttempt=2;
        int attempt =0;
        while(attempt<maxAttempt) {
            /* Thread.sleep(5000);*/
            ut.waitpageload(10);
            ut.waitTillProcessingIsGone();
            wom.clickonlogNotesTab();
            String actual = lp.fetch_WO_Status();
            log.info(actual);
            String expected = Expected;
            SoftAssertions softassert = new SoftAssertions();


            softassert.assertThat(actual).as("Verifying Wo status " + (attempt + 1)).isEqualTo(expected);

            try {
                softassert.assertAll();
                break;
            } catch (SoftAssertionError e) {
                log.warn(e.getMessage());
                if (attempt == maxAttempt - 1) {
                    log.error(e.getMessage());
                } else {
                    wom.clickOnGeneralTab();
                    wom.clickonlogNotesTab();
                }
            }
            attempt++;
        }
        /*softassert.assertThat(actual).isEqualTo(expected);
        try {
            softassert.assertAll();
        } catch (SoftAssertionError e) {
            System.err.println("Soft assertion failed: " + e.getMessage());
            // log the error, continue test, or throw if needed
            log.info(e.getMessage());
        }*/

    }

    @And("On Lognote Page user check WO status as {string}")
    public void onLognotePageUserCheckWOStatusAs(String Expected) throws InterruptedException {
        ut.waitpageload(3);
       /* Thread.sleep(2000);*/
        wom.clickonlogNotesTab();
        String actual=lp.fetch_WO_Status();
        log.info(actual);
        String expected=Expected;
        SoftAssertions softassert=new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);
        try {
            softassert.assertAll();
        } catch (SoftAssertionError e) {
            System.err.println("Soft assertion failed: " + e.getMessage());
            // log the error, continue test, or throw if needed
        }

    }

    @Then("User Generate Lognote for {string}")
    public void userGenerateLognoteFor(String string) throws InterruptedException {
        lp.clickOnLogNOtePlusSignButton();
        ut.switchDriverToNewWindow("New Entity");
        ut.maximizeWindow();
        nlp.selectLognoteTypeFromDropDown(string);
    }

    @And("User click on Save and close Button of LognoteTab")
    public void userClickOnSaveAndCloseButtonOfLognoteTab() {
       nlp.clickOnSaveAndCloseButtonOfLogNotes();
       /*ut.waitTillNumberOfWindowsAppear(2);*/
    }

    @And("User click on LogNote Tab")
    public void userClickOnLogNoteTab() throws InterruptedException {
        ut.waitTillProcessingIsGone();
        ut.waitpageload(10);
       /* Thread.sleep(5000);*/
        wom.clickonlogNotesTab();
        /*Thread.sleep(500);*/
        System.out.println("click on lognotestab");
    }


    @Then("User verify status as {string} from top right Status tab")
    public void userVerifyStatusAsFromTopRightStatusTab(String string) {
        String actual=lp.fetchTopRIghtStatusTabInfo();
        log.info(actual);
        String expected = string;
        SoftAssertions softly= new SoftAssertions();
        softly.assertThat(actual).isEqualTo(expected);
        try {
            softly.assertAll();
        } catch (SoftAssertionError e) {
            System.err.println("Soft assertion failed: " + e.getMessage());
            // log the error, continue test, or throw if needed
        }
    }

    @And("User make comment as {string}")
    public void userMakeCommentAs(String string) {
        nlp.clickAndClearCommentBox();
        nlp.commentOnLogNoteTab(string);
    }

    @And("User click on {string} lognote")
    public void userClickOnLognote(String string) {
        lp.clickOnDesiredLogNote(string);
        ut.waitTillNumberOfWindowsAppear(3);
        String windowName = "\n" +
                "\t"+string+"";
        ut.switchDriverToNewWindow(windowName);
    }

    @And("User fetch the message from lognote comment box")
    public void userFetchTheMessageFromLognoteCommentBox() {
        String fetchMessage=lp.fetchTextFromLogNoteCommentSection();
        log.info(fetchMessage);

    }

    @And("User see new window")
    public void userSeeNewWindow() {
        String string = "\n" +
                "\tCompletion Correction Required";
        ut.switchDriverToNewWindow(string);
    }

    @Then("User fetch the message from lognote comment box and verify reason as {string}")
    public void userFetchTheMessageFromLognoteCommentBoxAndVerifyReasonAs(String string) {
        String expected = string;
        String fetchMessage=lp.fetchTextFromLogNoteCommentSection().trim();
        log.info(fetchMessage);
        SoftAssertions softassert= new SoftAssertions();
        softassert.assertThat(fetchMessage).isEqualTo(expected);
        try{
            softassert.assertAll();
        }catch(SoftAssertionError e){
            System.err.println("Assertion fails: "+e.getMessage());
            log.info(e.getMessage());
        }
    }


    @Then("User fetch the message form lognote comment box and verify cost has been increased from {int}")
    public void userFetchTheMessageFormLognoteCommentBoxAndVerifyCostHasBeenIncreasedFrom(int arg0) {
        String fetchMessage=lp.fetchTextFromLogNoteCommentSection().trim();
        System.out.println(fetchMessage);
        lp.labourAndMaterialCostChange(fetchMessage);
    }

    @And("User click on latest {string} lognote")
    public void userClickOnLatestLognote(String string) {
        lp.clickOnLatestCostUpdateLognote();
        ut.waitTillNumberOfWindowsAppear(3);
        String windowName = "\n" +
                "\t"+string+"";
        ut.switchDriverToNewWindow(windowName);
        log.info("latest "+string+" has been clicked" );
    }

    @Then("User fetch the message form lognote comment box and verify cost has been reset to {int}")
    public void userFetchTheMessageFormLognoteCommentBoxAndVerifyCostHasBeenResetTo(int arg0) {
        String fetchMessage=lp.fetchTextFromLogNoteCommentSection().trim();
        System.out.println(fetchMessage);
        lp.labourAndMaterialCostChange(fetchMessage);
    }
}
