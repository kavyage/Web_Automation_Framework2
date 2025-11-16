package org.waf.stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.waf.framework.TestData;
import org.waf.pom.login.pages.LoginPage;
import org.waf.utils.CommonMethods;


public class StepDefinitions_Login {

    LoginPage loginPage = new LoginPage();
    CommonMethods methods = new CommonMethods();

    @Given("user launch and login ")
    public void user_launch_and_login() {
        loginPage.login();
    }


}
