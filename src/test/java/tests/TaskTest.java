package tests;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import pages.HomePage;
import org.testng.annotations.Test;
import org.testng.Assert;
import pages.CalculatorPage;


public class TaskTest {
    private HomePage homePage;
    private CalculatorPage calculatorPage;

    @BeforeClass
    public void openPage(){
        homePage = new HomePage(new EdgeDriver());
        homePage.openPage();
    }


    @Test(priority = 1)
    public void searchPriceCalculatorShouldGetToPriceCalculatorPage(){
        homePage.searchPriceCalculator();
        Assert.assertEquals(homePage.driver.getCurrentUrl(), CalculatorPage.PRICE_CALCULATOR_URL);
    }

    @Test(priority=2)
    public void addToEstimateTest(){
        
    }


}
