package ge.tbc.testautomation.tests;

import ge.tbc.testautomation.steps.CommonSteps;
import ge.tbc.testautomation.steps.SupportSteps;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseTest {
    WebDriver driver;
    CommonSteps commonSteps;
    SupportSteps supportSteps;
    @BeforeClass
    public void setUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://swoop.ge");
        commonSteps = new CommonSteps(driver);
        supportSteps = new SupportSteps(driver);
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
    }
}
