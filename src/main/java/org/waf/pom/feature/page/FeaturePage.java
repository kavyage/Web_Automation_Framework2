package org.waf.pom.feature.page;

import com.relevantcodes.extentreports.LogStatus;
import org.waf.framework.ExtentReporter;
import org.waf.framework.TestData;
import org.waf.pom.feature.locators.FeatureLocators;
import org.waf.utils.CommonMethods;
import org.waf.webdriver.WebDriverManager;
import org.testng.Assert;

public class FeaturePage extends WebDriverManager {
    CommonMethods methods = new CommonMethods();
    FeatureLocators featureLoc = new FeatureLocators();


    public void modelMethod() {
        try {
            methods.waitForElement(3);
            methods.sendTextToElement(featureLoc.ele, TestData.getData("string") + "_" + methods.generateRandomString());
            methods.clickElement(featureLoc.ele);
            if (TestData.getData("string").equalsIgnoreCase("string")) {
                //
            } else if (TestData.getData("string").equalsIgnoreCase("string")) {
                //
            }
            //
            ExtentReporter.logWithScreenshot(LogStatus.PASS, "string");
        } catch (Exception e) {
            ExtentReporter.logWithScreenshot(LogStatus.FAIL, e.getMessage());
            Assert.fail("string");
        }
    }


}
