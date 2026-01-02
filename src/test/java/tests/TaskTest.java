package tests;

import utils.DriverManager;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import pages.HomePage;
import pages.YOPmailPage;

import org.testng.annotations.Test;
import org.testng.Assert;
import pages.CalculatorPage;
import utils.URLs;
import utils.ExpectedResults;

public class TaskTest {

    private WebDriver driver;
    private HomePage homePage;
    private CalculatorPage calculatorPage;
    private YOPmailPage yopMailPage;


    @BeforeClass
    public void openPage() {
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
        calculatorPage = new CalculatorPage(driver);
        yopMailPage = new YOPmailPage(driver);
        homePage.openPage(URLs.GCP_HOME_URL);
    }

    @Test(priority = 1)
    public void searchPriceCalculatorTest() {
        homePage.searchPriceCalculator();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), URLs.SEARCH_RESULTS_URL);
    }

    @Test(priority = 2)
    public void selectSearchResultTest() {
        homePage.selectSearchResult();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), URLs.PRICE_CALCULATOR_URL);
    }

    @Test(priority = 3)
    public void openComputeEngineFormTest() {
        calculatorPage.clickAddToEstimate().clickComputeEngine();
        Assert.assertEquals(calculatorPage.getSelectedProductTitle(),
                ExpectedResults.COMPUTE_ENGINE_TITLE.getExpectedResult());
    }

    @Test(priority = 4)
    public void fillComputeEngineFormTest() {
        calculatorPage.fillComputeEngineForm();
    }

    @Test(priority = 5)
    public void copyLinkToSendTest() {
        Assert.assertTrue(
                calculatorPage.copyLinkToSend().startsWith(ExpectedResults.EESTIMATE_PREVIEW_LINK.getExpectedResult()));

    }

    @Test(priority = 6)
    public void openYOPmailTest(){
        yopMailPage.openPage(URLs.YOPMAIL);
        Assert.assertEquals(driver.getCurrentUrl(), URLs.YOPMAIL);
    }

   


}
