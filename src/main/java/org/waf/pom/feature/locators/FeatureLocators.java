package org.waf.pom.feature.locators;

import org.waf.pom.InitElements;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class FeatureLocators extends InitElements {

    @FindBy(xpath = "//....")
    public WebElement ele;


}
