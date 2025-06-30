package steps;

import conceptmain.pages.AFPLaunchingPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class AFPSteps {
    AFPLaunchingPage afp=new AFPLaunchingPage();
    @Then("User Switch to AFP invoice module software")
    public void userSwitchToAFPInvoiceModuleSoftware() {
        afp.openAFPInvoice();
    }

    @And("User select AFP catagory")
    public void userSelectAFPCatagory() {

    }
}
