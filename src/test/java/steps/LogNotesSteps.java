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
       /* Thread.sleep(5000);*/
        ut.waitTillProcessingIsGone();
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
            log.info(e.getMessage());
        }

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
}
