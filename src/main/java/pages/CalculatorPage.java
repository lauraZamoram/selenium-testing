package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import utils.InputFields;
import utils.LocatorsCalculatorPage;

public class CalculatorPage extends HomePage{
  

    public static final String PRICE_CALCULATOR_URL = "https://cloud.google.com/products/calculator";

    
    @FindBy(className = LocatorsCalculatorPage.ADD_TO_ESTIMATE_BUTTON)
    private WebElement addToEstimateButton;

    @FindBy(css = LocatorsCalculatorPage.ADD_COMPUTE_ENGINE_BUTTON)
    private WebElement addComputeEngineButton;

    @FindBy(id = LocatorsCalculatorPage.NUM_OF_INSTANCES_FIELD)
    private WebElement numOfInstancesField;

    @FindBy(xpath = LocatorsCalculatorPage.OS_SOFTWARE_LISTBOX)
    private WebElement osSoftwareListBox;

    @FindBy(css = LocatorsCalculatorPage.OS_SOFTWARE_OPTION)
    private WebElement osSoftwareOption;

    @FindBy(xpath = LocatorsCalculatorPage.VM_CLASS_BUTTON)
    private WebElement vmClassButton;

      public CalculatorPage(WebDriver driver) {
        super(driver);
    }



    public CalculatorPage clickAddToEstimate() {
        clickElement(addToEstimateButton);
        return this;
    }

    public CalculatorPage clickComputeEngine() {
        clickElement(addComputeEngineButton);
        return this;
    }

    public CalculatorPage fillComputeEngineForm() {
        numOfInstancesField.clear();
        inputString(numOfInstancesField, InputFields.NUM_OF_INSTANCES);
        clickElement(osSoftwareListBox);
        clickElement(osSoftwareOption);
        clickElement(vmClassButton);


        return this;
    }
}
