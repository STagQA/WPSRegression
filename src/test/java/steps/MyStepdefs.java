package steps;


import conceptmain.pages.MainPage;
import conceptmain.pages.WOManagementPage;
import conceptmain.utilities.Utilities;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;

//THis step defination class contain steps which are common for all tests
public class MyStepdefs {
    // page loading waits are in the stepDefinitions while fetching texts are in page methods


    public static final Logger log;
    MainPage mp=new MainPage();
    Utilities ut=new Utilities();
    WOManagementPage wom=new WOManagementPage();

    static {
        log = LogManager.getLogger(MyStepdefs.class);
    }

    @When("^User have credentials it gets login$")
    public void userHaveCredentialsItGetsLogin() {
    log.info("test has been passed");
    }

    @Given("User lands on MainPage")
    public void userLandsOnMainPage() {
        ut.waitpageload(2);
        String actual=mp.favouritePageTabText();
        Assert.assertTrue("Favourite Page assertion fails",actual.equals("Favourites"));
        log.info("USER IS ON MAIN PAGE APP LAUNCHED SUCCESSFULLY");
    }

    @When("User click on Work Order Management Tab")
    public void userClickOnWorkOrderManagementTab() {
        ut.waitpageload(2);
        ut.waitTillProcessingIsGone();
        wom.clickOnworkOrderManagementTab();
        String actual=wom.expectedTextofadvancedHelpdeskTab();
        Assert.assertTrue("asserting fails of WO managementTab",actual.trim().equals("Advanced Helpdesk"));
        log.info("WORK ORDER MANAGEMENT TAB CLICKED");

    }

    @And("User Refresh Work order")
    public void userRefreshWorkOrder() {
        ut.waitpageload(10);
        /* Thread.sleep(5000);*/
        ut.waitTillProcessingIsGone();
        wom.clickonlogNotesTab();
        /*Thread.sleep(500);*/
        System.out.println("click on lognotestab");
        ut.waitTillProcessingIsGone();
        /*Thread.sleep(5000);*/
        wom.clickOnGeneralTab();

    }
}
