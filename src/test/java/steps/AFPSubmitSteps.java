package steps;

import conceptmain.pages.AFPPreapprivals;
import conceptmain.pages.AFPSubmitPage;
import conceptmain.utilities.edgeDriverContext;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AFPSubmitSteps {
    public static final Logger log;
    static {
        log = LogManager.getLogger(AssignResourceSteps.class);
    }
    private final edgeDriverContext context;
    private AFPPreapprivals afppre;
    private AFPSubmitPage afpsubmit;
    public AFPSubmitSteps(edgeDriverContext context) {
        this.context = context;
    }
    @And("User verify it is on {string} page")
    public void userVerifyItIsOnPage(String arg0) {
        afpsubmit=new AFPSubmitPage(context.getAfpDriver());
        System.out.println("Driver is on page "+afpsubmit.fetchTitle());
        System.out.println("Verify method has been executed");
    }

    @And("User click on contactGroupId and select option as {string}")
    public void userClickOnContactGroupIdAndSelectOptionAs(String string) {
       afpsubmit.clickonContactGroupIDTab();
       afpsubmit.clickOnOption(string);
    }

    @And("User filter the child work order")
    public void userFilterTheChildWorkOrder() {
        afpsubmit.clickOnFilterIcon();
        afpsubmit.clickOnContainsInputTabandEnterWOID();
        afpsubmit.clickOnFilterButton();
    }
}
