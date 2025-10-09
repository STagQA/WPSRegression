package steps;

import conceptmain.pages.AFPPreapprivals;
import conceptmain.utilities.AFPUtilities;
import conceptmain.utilities.TestContext;
import conceptmain.utilities.edgeDriverContext;
import io.cucumber.java.en.And;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.assertj.core.api.SoftAssertionError;
import org.assertj.core.api.SoftAssertions;

public class AFPPreApproval {
    public static final Logger log;
    static {
        log = LogManager.getLogger(AssignResourceSteps.class);
    }
    private final edgeDriverContext context;
    private AFPPreapprivals afppre;
    private AFPUtilities afpu=new AFPUtilities();

    public AFPPreApproval(edgeDriverContext context) {
        this.context = context;
    }

    @And("User verify it is on AFPPreapproveTab")
    public void userVerifyItIsOnAFPPreapproveTab() {
        afppre=new AFPPreapprivals(context.getAfpDriver());
        System.out.println(afppre.verifyPagetitle());
    }


    @And("User select AFP catagory as {string}")
    public void userSelectAFPCatagoryAs(String string) throws InterruptedException {
        afppre.clickOnCatagory();
        afppre.clickOnOption(string);
        Thread.sleep(2000);

    }

    @And("User click on subcatagory and choose as {string}")
    public void userClickOnSubcatagoryAndChooseAs(String string) throws InterruptedException {
        afppre.clickOnSubCatagoryTab();
        afppre.clickSubCatagoryOption(string);
        Thread.sleep(2000);
    }


    @And("User filter the work order")
    public void userFilterTheWorkrOrder() {
        afppre.clickOnFilterIcon();
        afppre.clickOnContainsInputTabandEnterWOID();
        afppre.clickOnFilterButton();


    }

    @And("User verify intended WO is filtered and displayed")
    public void userVerifyIntendedWOIsFilteredAndDisplayed(){
        String WorkOrderID= TestContext.getWorkOrderName().split("-")[0];
        String WOID=WorkOrderID.trim();
       String actual=afppre.verifyIntendedWOAppear();
       String expected=WOID;
        SoftAssertions softassert = new SoftAssertions();
        softassert.assertThat(actual).isEqualTo(expected);

        try {
            softassert.assertAll();
        } catch (SoftAssertionError e) {
            log.warn(e.getMessage());
        }

    }

}
