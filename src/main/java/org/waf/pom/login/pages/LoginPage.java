package org.waf.pom.login.pages;

import com.relevantcodes.extentreports.LogStatus;
import org.waf.webdriver.WebDriverManager;
import org.waf.framework.ConfigurationManager;
import org.waf.framework.ExtentReporter;
import org.waf.framework.TestData;
import org.waf.pom.login.locators.LoginLocators;
import org.waf.utils.CommonMethods;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.time.Duration;


public class LoginPage extends WebDriverManager {
    private static final String ENV = ConfigurationManager.getPropertyValue("ENV");

    public static final String URL = ConfigurationManager.getPropertyValue("STRING_" + ENV);
    //

    WebDriver driver = getDriver();
    LoginLocators loginLocators = new LoginLocators();
    CommonMethods methods = new CommonMethods();

    public void launch() {
        driver.get(URL);
    }

    public void login() {
        try {
            driver.get(URL);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
            methods.sendTextToElement(loginLocators.ele, ConfigurationManager.getPropertyValue("STRING"));
            methods.clickElement(loginLocators.ele);
            methods.sendTextToElement(loginLocators.ele, ConfigurationManager.getPropertyValue("STRING"));
            methods.clickElement(loginLocators.ele);
            methods.clickElement(loginLocators.ele);
            methods.clickElement(loginLocators.ele);
            methods.waitForElement(7);
            ExtentReporter.log(LogStatus.PASS, URL + " Launched application");
        } catch (Exception e) {
            ExtentReporter.log(LogStatus.FAIL, "Unable to login to the application");
            Assert.fail();
        }
    }


}

