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
        log.info("User is on Main Page app launched successfully");
    }

    @When("User click on Work Order Management Tab")
    public void userClickOnWorkOrderManagementTab() {
        ut.waitpageload(2);
        wom.clickOnworkOrderManagementTab();
        log.info("User click on WO management Tab");
        String actual=wom.expectedTextofadvancedHelpdeskTab();
        Assert.assertTrue("asserting fails of WO managementTab",actual.trim().equals("Advanced Helpdesk"));
        log.info("Wo management:Advanced help desk assertion passed");

    }

}
