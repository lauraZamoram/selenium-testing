package tests;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import pages.HomePage;
import org.testng.annotations.Test;
import data.ExpectedResults;
import data.URLs;
import org.testng.Assert;
import pages.CalculatorPage;
import utils.TestListener;
import pages.factory.GcpFactory;
import pages.factory.PageTypes;

@Listeners({ TestListener.class })

public class GCPTest implements ExpectedResults, URLs, PageTypes {

    private static final GcpFactory gcpFactory = new GcpFactory();

    private HomePage homePage;
    private CalculatorPage calculatorPage;

    
    @BeforeClass(alwaysRun = true)
    public void openPage() {
        homePage = (HomePage) gcpFactory.getPage(GCP_HOME);
        calculatorPage = (CalculatorPage) gcpFactory.getPage(GCP_CALCULATOR);
        homePage.openPage(GCP_HOME_URL);
    }

    
    @Test(priority = 1, groups = { "regression", "smoke" })
    public void searchPriceCalculatorTest() {
        homePage.searchPriceCalculator();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), SEARCH_RESULTS_URL);
    }

    @Test(priority = 2, groups = { "regression", "smoke" })
    public void selectSearchResultTest() {
        homePage.selectSearchResult();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), PRICE_CALCULATOR_URL);
    }

    @Test(priority = 3, groups = { "regression", "smoke" })
    public void openComputeEngineFormTest() {
        calculatorPage.clickAddToEstimate().clickComputeEngine();
        Assert.assertEquals(calculatorPage.getSelectedProductTitle(),
                COMPUTE_ENGINE_TITLE);
    }

    @Test(priority = 4, groups = { "regression" })
    public void fillComputeEngineFormTest() {
        calculatorPage.fillComputeEngineForm();
    }

    @Test(priority = 5, groups = { "regression" })
    public void copyLinkToSendTest() {
        Assert.assertTrue(
                calculatorPage.copyLinkToSend().startsWith(ESTIMATE_PREVIEW_LINK));

    }

}
