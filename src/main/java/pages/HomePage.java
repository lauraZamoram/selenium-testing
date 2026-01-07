package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import data.InputFields;
import pages.locators.LocatorsHomePage;

/**
 * Page object to interact with the Google Cloud home page.
 * Provides methods to get to the price calculator page.
 */
public class HomePage extends BasePage implements LocatorsHomePage, InputFields{

    @FindBy(css = SEARCH_BUTTON)
    private WebElement searchButton;

    @FindBy(xpath = INPUT_SEARCH_FIELD)
    private WebElement inputSearchField;

    @FindBy(xpath = COMPLETE_SEARCH_BUTTON)
    private WebElement completeSearchButton;

    @FindBy(css = SEARCH_CALCULATOR_RESULT)
    private WebElement searchCalculatorResult;

    /**
     * Initializes the page object with the WebDriver instance.
     * @param driver The WebDriver instance.
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Searches for the GCP Price Calculator to get the displayed results.
     * @return The current HomePage instance for method chaining.
     */
    public HomePage searchPriceCalculator() {
        clickElement(searchButton);
        inputString(inputSearchField, SEARCH_CALCULATOR_TEXT);
        clickElement(completeSearchButton, searchCalculatorResult);
        logger.info("The GCP Price calculator has been searched");
        return this;
    }

    /**
     * Selects the search result for the Price Calculator to get to the Calculator GCP Page.
     * @return The current HomePage instance for method chaining.
     */
    public HomePage selectSearchResult(){
        clickElement(searchCalculatorResult);
        logger.info("The link of Price Calculator Page has been clicked");
        return this;
    }

    

    

}
