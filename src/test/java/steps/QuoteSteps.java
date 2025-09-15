package steps;

import conceptmain.pages.*;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class QuoteSteps {
    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();
    LognotesPage lp=new LognotesPage();
    QuotePage qp=new QuotePage();
    newQuotePage nqp=new newQuotePage();
    static {
        log = LogManager.getLogger(QuoteSteps.class);
    }

  //No usage
    @And("User issue quote of <{int} pounds")
    public void userIssueQuoteOfPounds(int number) throws InterruptedException {
        wom.clickonIssuedQuotes();
        qp.clickonquotePagePlusSignButton();
        wom.driverswitchToQuotePage();
        qp.requestQuoteByname("Ravi Somayajula");
        qp.clickOnsaveQuoteButton();
        Thread.sleep(5000);
        /*ut.impliwaitinmillis(5000);*/
        qp.clicOnNewQuotePlusSign();   //DOes get activate after saving quote
        qp.switchtoNewQuoteGenerationPage();
        nqp.fillEstimateLabourAndMaterialTabcredentials("100","100");
        log.info("Generate quote is < "+number);
        nqp.clickOnSaveAndCloseButton();
         Thread.sleep(500);
        ut.getallWindoeNames();
        nqp.checkOnWhichPageBrowserIs();
        qp.clickOnIssueQuoteButton();
        qp.clickOnValidationOkButton();
        ut.waitpageload(2);
        qp.clickOnsaveQuoteButton();
        Thread.sleep(5000);
        qp.clickOnIssueQuoteButton();
        System.out.println("waitfor approvedoen");

    }

    @And("User approve the Quote")
    public void userApproveTheQuote() throws InterruptedException {
        Thread.sleep(2000);
        qp.clickOnApproveButton();
       Thread.sleep(2000);
        ut.executeCloseWindow(1);
        Thread.sleep(5000);
        ut.getallWindoeNames();
        nqp.checkOnWhichPageBrowserIs();
    }


    @And("User create billable quote requested by {string}")
    public void userCreateBillableQuoteRequestedBy(String name) throws InterruptedException {
        ut.waitTillProcessingIsGone();
        wom.clickonIssuedQuotes();
        qp.clickonquotePagePlusSignButton();
        wom.driverswitchToQuotePage();
        qp.requestQuoteByname(name);
        qp.clickOnsaveQuoteButton();
        Thread.sleep(5000);
        /*ut.impliwaitinmillis(5000);*/
        qp.clicOnNewQuotePlusSign();      //DOes get activate after saving quote
        qp.switchtoNewQuoteGenerationPage();
    }

    @And("issue quote with  estimated labour {string} estimated material {string} and estimated time{string} hours and {string} minutes")
    public void issueQuoteWithEstimatedLabourEstimatedMaterialAndEstimatedTimeHoursAndMinutes(String labour, String material, String hours, String minutes) throws InterruptedException {
        nqp.fillEstimateLabourAndMaterialTabcredentials(labour,material);
        Thread.sleep(500);
        nqp.fillEstimateTimeTab(hours);
        Thread.sleep(500);
        nqp.fillMinuteTab(minutes);
        nqp.clickOnSaveAndCloseButton();
        Thread.sleep(500);
     }

    @And("User issue the Quote")
    public void userIssueTheQuote() throws InterruptedException {
        ut.getallWindoeNames();
        nqp.checkOnWhichPageBrowserIs();
       /* qp.clickOnIssueQuoteButton();
        qp.clickOnValidationOkButton();*/
        ut.waitpageload(2);
        qp.clickOnsaveQuoteButton();
        Thread.sleep(5000);
        qp.clickOnIssueQuoteButton();
        Thread.sleep(500);
        System.out.println("waitfor approvedoen");

    }

    @And("User close the Quote window")
    public void userCloseTheQuoteWindow() throws InterruptedException {
        Thread.sleep(2000);
        ut.executeCloseWindow(1);
        Thread.sleep(5000);
        ut.getallWindoeNames();
        nqp.checkOnWhichPageBrowserIs();
    }
}
