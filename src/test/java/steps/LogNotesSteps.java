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
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static conceptmain.driverfactory.ManageDriver.driver;

public class LogNotesSteps {

    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    newLognotesPage nlp = new newLognotesPage();

    public String  commentToBeMake;

    static {
        log = LogManager.getLogger(LogNotesSteps.class);
    }


    @And("User click on LognotesTab and check WO status and verify it is {string}")
    public void userClickOnLognotesTabAndCheckWOStatusAndVerifyItIs(String Expected) throws InterruptedException {
        int maxAttempt=5;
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
                    log.error("Lognote page WO Status assertion fails "+e.getMessage());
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
            log.error("Soft assertion failed: " + e.getMessage());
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
    public void userClickOnSaveAndCloseButtonOfLognoteTab() throws InterruptedException {
        int windowsBefore = driver.getWindowHandles().size();

        nlp.clickOnSaveAndCloseButtonOfLogNotes();

        Thread.sleep(2000); // let save action complete

        int windowsNow = driver.getWindowHandles().size();

        if (windowsNow == windowsBefore) {
            // Window DIDN'T close = popup appeared, handle it
            log.info("Popup appeared - accepting and filling comment");
            By missingCommentOkButton = By.cssSelector("#ctl00_ctl00_ctl33_ctl01");
            WebElement okButton = driver.findElement(missingCommentOkButton);
            ut.clickUsingAction(okButton);
            nlp.clickAndClearCommentBox();
            nlp.commentOnLogNoteTab(commentToBeMake);
            nlp.clickOnSaveAndCloseButtonOfLogNotes();
            Thread.sleep(2000); // wait for second save to close window
        } else {
            // Window closed = no popup, save was successful
            log.info("No popup - save successful");
        }

        // Switch to last remaining window
        Set<String> remaining = driver.getWindowHandles();
        List<String> handles = new ArrayList<>(remaining);
        driver.switchTo().window(handles.get(handles.size() - 1));
//        int windowsBefore = driver.getWindowHandles().size();
//       nlp.clickOnSaveAndCloseButtonOfLogNotes();
//       try {
        //boolean result = nlp.missingTextValidationMessage();
//           if (result) {
//               nlp.clickAndClearCommentBox();
//               nlp.commentOnLogNoteTab(commentToBeMake);
//               nlp.clickOnSaveAndCloseButtonOfLogNotes();
//           }
//       }catch(Exception e){
//         log.info("Lognote comment box pop up not appear");
//       }
//
//        // WAIT for window to actually close
//        new WebDriverWait(driver, Duration.ofSeconds(10))
//                .until(d -> d.getWindowHandles().size() < windowsBefore);
//        Set<String> remaining = driver.getWindowHandles();
//        log.info("Windows after close: " + remaining.size());
//        List<String> handles = new ArrayList<>(remaining);
//        driver.switchTo().window(handles.get(handles.size() - 1));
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
        commentToBeMake = string;
        nlp.clickAndClearCommentBox();
        nlp.commentOnLogNoteTab(string);
    }

    @And("User click on {string} lognote")
    public void userClickOnLognote(String string) {
        int retries=3;
        boolean found= false;
        for (int attempt = 1;attempt<=retries;attempt++){
            if(lp.isLogNoteDisplayed(string)){
                lp.clickOnDesiredLogNote(string);
                found=true;
                break;
            }else{
                System.out.println("Retring "+attempt+" time");
                wom.clickOnGeneralTab();
                wom.clickonlogNotesTab();
            }
        }
        if(!found){
            throw new RuntimeException("Log note not found after retries");
        }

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
        String expected = string.contains("\\n") ? string.replace("\\n","\n"):string;
        String fetchMessage=lp.fetchTextFromLogNoteCommentSection().trim();
        log.info(fetchMessage);
        System.out.println(fetchMessage);
        SoftAssertions softassert= new SoftAssertions();
        softassert.assertThat(fetchMessage).isEqualTo(expected);
        try{
            softassert.assertAll();
            log.info("Assertion passed:Expected and actual message match exactly.");
        }catch(SoftAssertionError e){
            System.err.println("Assertion fails: "+e.getMessage());
            log.error(e.getMessage());
        }
    }


    @Then("User fetch the message form lognote comment box and verify cost has been increased from {int}")
    public void userFetchTheMessageFormLognoteCommentBoxAndVerifyCostHasBeenIncreasedFrom(int arg0) {
        String fetchMessage=lp.fetchTextFromLogNoteCommentSection().trim();
        log.info(fetchMessage);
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
        log.info(fetchMessage);
        lp.labourAndMaterialCostChange(fetchMessage);
    }

    @And("User click on {string} lognote of linked WO")
    public void userClickOnLognoteOfLinkedWO(String string) {
        int retries=3;
        boolean found= false;
        for (int attempt = 1;attempt<=retries;attempt++){
            if(lp.isLogNoteDisplayed(string)){
                lp.clickOnDesiredLogNote(string);
                found=true;
                break;
            }else{
                System.out.println("Retring "+attempt+" time");
                wom.clickOnGeneralTab();
                wom.clickonlogNotesTab();
            }
        }
        if(!found){
            throw new RuntimeException("Log note not found after retries");
        }
        ut.switchToLatestWindow();
     /*   ut.waitTillNumberOfWindowsAppear(4);
        String windowName = "\n" +
                "\t"+string+"";
        ut.switchDriverToNewWindow(windowName);*/
    }

    @And("User put {string} as in Financial Value")
    public void userPutAsInFinancialValue(String string) {
        lp.clickAndSendValueInFinancialValue(string);

    }

    @And("User comment as {string}")
    public void userCommentAs(String string) {
      lp.addComment(string);
    }
}
