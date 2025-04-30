package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import conceptmain.pages.SigninPage;
import conceptmain.propertyreader.PropertyReader;
import conceptmain.utilities.Utilities;
import io.cucumber.java.Scenario;

public class Hooks extends Utilities {

    @Before
    public void setup(){
      selectBrowser(PropertyReader.getInstance().getProperty("browser"));
      System.out.println("Loogin only once");
      SigninPage sp=new SigninPage();
      sp.enterID();
      sp.enter_password();
      sp.clickonSignInButton();

    }

    @After
    public void tearDown(Scenario scenario){
      closebrowser();
    }
}
