package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import data.InputFields;
import pages.locators.LocatorsHomePage;
import utils.LoggerConfig;

/**
 * Page object class for interacting with the Google Cloud home page.
 * Provides methods to search for the price calculator and select search results.
 */
public class HomePage extends BasePage {


    @FindBy(css = LocatorsHomePage.SEARCH_BUTTON)
    private WebElement searchButton;

    @FindBy(xpath = LocatorsHomePage.INPUT_SEARCH_FIELD)
    private WebElement inputSearchField;

    @FindBy(xpath = LocatorsHomePage.COMPLETE_SEARCH_BUTTON)
    private WebElement completeSearchButton;

    @FindBy(css = LocatorsHomePage.SEARCH_CALCULATOR_RESULT)
    private WebElement searchCalculatorResult;

    



    /**
     * Constructor for HomePage.
     * Initializes the page object with the provided WebDriver instance.
     *
     * @param driver The WebDriver instance for browser interactions.
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Searches for the GCP Price Calculator by clicking the search button,
     * entering the search text, and completing the search to display results.
     *
     * @return The current HomePage instance for method chaining.
     */
    public HomePage searchPriceCalculator() {
        clickElement(searchButton);
        inputString(inputSearchField, InputFields.SEARCH_CALCULATOR_TEXT);
        clickElement(completeSearchButton, searchCalculatorResult);
        LoggerConfig.logger.info("The GCP Price calculator has been searched");
        return this;
    }

    /**
     * Selects the search result for the Price Calculator by clicking on it.
     *
     * @return The current HomePage instance for method chaining.
     */
    public HomePage selectSearchResult(){
        clickElement(searchCalculatorResult);
        LoggerConfig.logger.info("The link of Price Calculator Page has been clicked");
        return this;
    }

    

    

}
