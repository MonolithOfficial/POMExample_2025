package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.data.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SupportTests extends BaseTest{
    @Test(description = "Validate correct functioning of autocomplete on support page")
    public void testAutoCompleteFeatureOnSupportPage(){
        boolean result = supportSteps.fillSupportInputAndReturnSuggestion(Constants.HELP_INPUT_SAMPLE_TEXT);

        Assert.assertTrue(result);


        // fluent interface
        supportSteps
                .step1() // aseti saxelebi ar mosula ( ͡° ͜ʖ ͡°)
                .step2()
                .step1();
    }
}
