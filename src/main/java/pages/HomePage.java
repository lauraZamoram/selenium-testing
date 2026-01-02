package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import utils.InputFields;
import utils.LocatorsHomePage;
import utils.LoggerConfig;

public class HomePage extends BasePage {


    @FindBy(css = LocatorsHomePage.SEARCH_BUTTON)
    private WebElement searchButton;

    @FindBy(xpath = LocatorsHomePage.INPUT_SEARCH_FIELD)
    private WebElement inputSearchField;

    @FindBy(xpath = LocatorsHomePage.COMPLETE_SEARCH_BUTTON)
    private WebElement completeSearchButton;

    @FindBy(css = LocatorsHomePage.SEARCH_CALCULATOR_RESULT)
    private WebElement searchCalculatorResult;

    



    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage searchPriceCalculator() {
        clickElement(searchButton);
        inputString(inputSearchField, InputFields.SEARCH_CALCULATOR_TEXT);
        clickElement(completeSearchButton, searchCalculatorResult);
        LoggerConfig.logger.info("The GCP Price calculator has been searched");
        return this;
    }

    public HomePage selectSearchResult(){
        clickElement(searchCalculatorResult);
        LoggerConfig.logger.info("The link of Price Calculator Page has been clicked");
        return this;
    }

    

    

}
