package tests;

import utils.DriverManager;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import pages.HomePage;

import org.testng.annotations.Test;
import org.testng.Assert;
import pages.CalculatorPage;
import utils.URLs;
import utils.ExpectedResults;
import utils.TestListener;

@Listeners({TestListener.class})
/**
 * Test class for GCP (Google Cloud Platform) related functionality.
 * This class contains test methods to verify the behavior of the GCP price calculator and related pages.
 */
public class GCPTest {

    private WebDriver driver;
    private HomePage homePage;
    private CalculatorPage calculatorPage;


    /**
     * Sets up the test environment by initializing the WebDriver and page objects,
     * and opening the GCP home page.
     */
    @BeforeClass(alwaysRun = true)
    public void openPage() {
        driver = DriverManager.getDriver();
        homePage = new HomePage(driver);
        calculatorPage = new CalculatorPage(driver);
        homePage.openPage(URLs.GCP_HOME_URL);
    }

    
    /**
     * Tests searching for the price calculator on the home page.
     * Verifies that the URL changes to the search results page.
     */
    @Test(priority = 1, groups = {"regression","smoke"})
    public void searchPriceCalculatorTest() {
        homePage.searchPriceCalculator();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), URLs.SEARCH_RESULTS_URL);
    }

    /**
     * Tests selecting the search result to navigate to the price calculator page.
     * Verifies that the URL changes to the price calculator page.
     */
    @Test(priority = 2, groups = {"regression","smoke"})
    public void selectSearchResultTest() {
        homePage.selectSearchResult();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), URLs.PRICE_CALCULATOR_URL);
    }

    /**
     * Tests opening the Compute Engine form in the calculator page.
     * Verifies that the selected product title matches the expected Compute Engine title.
     */
    @Test(priority = 3, groups = {"regression","smoke"})
    public void openComputeEngineFormTest() {
        calculatorPage.clickAddToEstimate().clickComputeEngine();
        Assert.assertEquals(calculatorPage.getSelectedProductTitle(),
                ExpectedResults.COMPUTE_ENGINE_TITLE.getExpectedResult());
    }

    /**
     * Tests filling out the Compute Engine form with required data.
     */
    @Test(priority = 4, groups = {"regression"})
    public void fillComputeEngineFormTest() {
        calculatorPage.fillComputeEngineForm();
    }

    /**
     * Tests copying the link to send the estimate.
     * Verifies that the copied link starts with the expected estimate preview link.
     */
    @Test(priority = 5, groups = {"regression"})
    public void copyLinkToSendTest() {
        Assert.assertTrue(
                calculatorPage.copyLinkToSend().startsWith(ExpectedResults.EESTIMATE_PREVIEW_LINK.getExpectedResult()));

    }

    

   


}
