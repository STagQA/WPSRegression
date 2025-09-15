package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;

public class securityStepDefinations {
  /*  Hooks hk=new Hooks();
    private String PROTECTED = "https://stageconcept.dwp-estates-integrator.co.uk/DWPStagedEvo/!System/Security/Login.aspx?ReturnUrl=%2fDWPStagedEvo%2f!System%2fTasks%2fF_TASKS%2fViewF_TASKSItems.aspx%3f";

    @Then("I should be redirected to the login screen")
    public void iShouldBeRedirectedToTheLoginScreen() {
        bravedriver.manage().deleteAllCookies(); // safe: this is a dedicated no-login session
        bravedriver.get(PROTECTED);

    }

    @When("I open the protected Tasks page")
    public void iOpenTheProtectedTasksPage() {
        String url = driver.getCurrentUrl().toLowerCase();
        if (!(url.contains("login") || url.contains("signin"))) {
            throw new AssertionError("Protected page accessible without auth: " + url);
        }
    }*/
}
