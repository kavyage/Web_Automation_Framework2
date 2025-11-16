package org.waf.stepdefinition.feature;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.waf.framework.TestData;
import org.waf.pom.feature.page.FeaturePage;

public class StepDefinitions_Feature {

    FeaturePage featurepg = new FeaturePage();
    //

    @Then("create amenities for park and facilities and click save button {string}")
    public void create_amenities_for_park_and_facilities_and_click_save_button(String testcaseID) {
        TestData.readTestData(testcaseID, "PString");
        featurepg.modelMethod();
    }

    @When("user is able to validate Facility table and it is automatically sorted by Name column")
    public void user_is_able_to_activities_and_activity_table_is_automatically_sorted_by_name_column() {
        TestData.readTestData("TC_01", "String");
        featurepg.modelMethod();
    }


}
