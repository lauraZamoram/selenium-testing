package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import data.InputFields;
import data.URLs;
import pages.locators.LocatorsCalculatorPage;
import utils.LoggerConfig;

/**
 * Page object class for interacting with the Google Cloud Calculator page.
 * Provides methods to add resources to estimates, fill forms, and retrieve information.
 */
public class CalculatorPage extends BasePage {
    
    @FindBy(css = LocatorsCalculatorPage.SELECTED_PRODUCT_TITLE)
    private WebElement selectedProductTitle;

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

    @FindBy(xpath = LocatorsCalculatorPage.MACHINE_SERIES_LISTBOX)
    private WebElement machineSeriesLsitbox;

    @FindBy(xpath = LocatorsCalculatorPage.N1_SERIES_LISTBOX_OPTION)
    private WebElement n1SeriesListboxOption;

    @FindBy(xpath = LocatorsCalculatorPage.MACHINE_TYPE_LISTBOX)
    private WebElement machineTypeListbox;

    @FindBy(xpath = LocatorsCalculatorPage.N1_STANDARD_8_MACHINE_TYPE_LISTBOX_OPTION)
    private WebElement n1Standard8MachineTypeListboxOption;

    @FindBy(xpath = LocatorsCalculatorPage.ADD_GPUS_SWITCH)
    private WebElement addGPUsSwitch;

    @FindBy(xpath = LocatorsCalculatorPage.GPU_TYPE_LISTBOX)
    private WebElement gpuTypeListbox;

    @FindBy(xpath = LocatorsCalculatorPage.GPU_TYPE_LISTBOX_OPTION)
    private WebElement gpuTypeListboxOption;

    @FindBy(xpath = LocatorsCalculatorPage.SSD_LISTBOX)
    private WebElement ssdListbox;

    @FindBy(xpath = LocatorsCalculatorPage.SSD_LISTBOX_OPTION)
    private WebElement ssdListboxOption;

    @FindBy(xpath = LocatorsCalculatorPage.SHARE_ESTIMATE_BUTTON)
    private WebElement shareEstimateButton;

    @FindBy(xpath = LocatorsCalculatorPage.COPY_LINK_BUTTON)
    private WebElement copyLinkButton;

    @FindBy(css = LocatorsCalculatorPage.OPEN_ESTIMATE_SUMMARY_BUTTON)
    private WebElement openEstimateSummaryButton;

    /**
     * Constructor for CalculatorPage.
     * Initializes the page object with the provided WebDriver instance.
     *
     * @param driver The WebDriver instance for browser interactions.
     */
    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicks the "Add to estimate" button to start adding a new resource.
     *
     * @return The current CalculatorPage instance for method chaining.
     */
    public CalculatorPage clickAddToEstimate() {
        clickElement(addToEstimateButton);
        LoggerConfig.logger.info("'Add to estimate' button clicked");
        return this;
    }

    /**
     * Clicks the "Add Compute Engine" button to select Compute Engine as the resource type.
     *
     * @return The current CalculatorPage instance for method chaining.
     */
    public CalculatorPage clickComputeEngine() {
        clickElement(addComputeEngineButton);
        LoggerConfig.logger.info("Compute Engine resource selected");
        return this;
    }

    /**
     * Fills the Compute Engine form with predefined values, including number of instances and machine series.
     * Note: Some form fields are commented out and not currently fille because of so many failed locators.
     *
     * @return The current CalculatorPage instance for method chaining.
     */
    public CalculatorPage fillComputeEngineForm() {
        numOfInstancesField.clear();
        inputString(numOfInstancesField, InputFields.NUM_OF_INSTANCES);

        clickElement(machineSeriesLsitbox, n1SeriesListboxOption);
        clickElement(n1SeriesListboxOption);
        // clickListboxElement(machineTypeListbox,n1Standard8MachineTypeListboxOption);
        // clickElement(n1Standard8MachineTypeListboxOption);
        // clickElement(addGPUsSwitch);
        LoggerConfig.logger.info("Compute Engine form completed");
        return this;
    }

    /**
     * Opens the estimate summary in a new tab and retrieves the URL for sharing.
     * Updates the URLs.ESTIMATED_SUMMARY with the new URL.
     *
     * @return The URL of the estimate summary page.
     */
    public String copyLinkToSend() {

        clickElement(openEstimateSummaryButton);
        URLs.ESTIMATED_SUMMARY = switchToNewTabAndGetUrl();
        LoggerConfig.logger.warn("Webdriver has switched to a new page");
        return  URLs.ESTIMATED_SUMMARY;
    }

    /**
     * Retrieves the title of the selected product from the page.
     *
     * @return The text of the selected product title element.
     */
    public String getSelectedProductTitle() {
        return selectedProductTitle.getText();
    }
}
