package ge.tbc.testautomation.steps;

import ge.tbc.testautomation.pages.CommonPage;
import org.openqa.selenium.WebDriver;

public class CommonSteps {
    CommonPage commonPage = new CommonPage();
    WebDriver driver;

    public CommonSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void goToSupportPage(){
        driver.findElement(commonPage.supportLink).click();
    }
}
