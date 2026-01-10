package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import data.InputFields;
import pages.factory.GcpCalculatorFactory;
import pages.locators.LocatorsHomePage;

/**
 * Page object to interact with the Google Cloud home page.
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

    @FindBy(css = SEARCH_MARKETPLACE_RESULT)
    private WebElement searchMarketplaceResult;

    /**
     * Initializes the page object.
     * @param driver The WebDriver instance.
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Searches for the specified GCP product
     * @param input text of the product to search
     * @param elementToWaitFor element that should appear after searching
     * @return The current HomePage instance
     */
    private HomePage searchProduct(String input, WebElement elementToWaitFor) {
        clickElement(searchButton);
        inputString(inputSearchField, input);
        clickElement(completeSearchButton, elementToWaitFor);
        
        return this;
    }

    /**
     * Selects the search result for the GCP product to get to the Product GCP Page.
     * @param searchResult WebElement to click that contains the link of the GCP Product Page
     * @return The current HomePage 
     */
    private HomePage selectSearchResult(WebElement searchResult){
        clickElement(searchResult);
        return this;
    }

    /**
     * method to go to the GCP Calculator Page
     * @return CalculatorPage to then interact with that page
     */
     public CalculatorPage getCalculatorPage(){
        searchProduct(SEARCH_CALCULATOR_TEXT,searchCalculatorResult)
        .selectSearchResult(searchCalculatorResult);
        logger.info("The GCP Calcutor has been searched");
        return new GcpCalculatorFactory().getPage();
    }
    
    /**
     * method to go to the GCP Marketplace Page
     * @return MarketplacePage to then interact with that page
     */
    public MarketplacePage getMarketplacePage(){
        searchProduct(MARKETPLACE_TEXT, searchMarketplaceResult)
        .selectSearchResult(searchMarketplaceResult);
        logger.info("The GCP Marketplace has been searched");
        return new MarketplacePage();
    }

    

}
