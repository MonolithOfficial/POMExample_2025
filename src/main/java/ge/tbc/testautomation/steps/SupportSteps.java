package ge.tbc.testautomation.steps;

import ge.tbc.testautomation.data.Constants;
import ge.tbc.testautomation.pages.SupportPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SupportSteps {
    SupportPage supportPage = new SupportPage();
    WebDriver driver;

    public SupportSteps(WebDriver driver) {
        this.driver = driver;
    }

    public boolean fillSupportInputAndReturnSuggestion(String message){
        WebElement helpInput = driver.findElement(supportPage.helpInput);
        helpInput.sendKeys(message);

        List<WebElement> suggestions = driver.findElements(By.xpath(
                "//input[contains(@placeholder,'?')]//following::div[contains(@data-testid, 'suggestion')]"
        ));
        return suggestions.stream().allMatch(e -> e.getText().contains(Constants.HELP_INPUT_SAMPLE_TEXT));
    }

    public SupportSteps step1(){
        // logic happens

        return this;
    }

    public SupportSteps step2(){
        // logic happens

        return this;
    }
}
