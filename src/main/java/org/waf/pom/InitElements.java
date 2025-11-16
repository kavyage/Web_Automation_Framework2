package org.waf.pom;

import org.waf.webdriver.WebDriverManager;
import org.openqa.selenium.support.PageFactory;


public class InitElements extends WebDriverManager {

    public InitElements() {
        PageFactory.initElements(getDriver(), this);
    }
}
