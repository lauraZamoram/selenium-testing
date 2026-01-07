package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import data.InputFields;
import pages.locators.LocatorsCalculatorPage;

/**
 * Page object to interact with the Google Cloud Calculator page.
 * Provides methods to add resources to estimates, fill forms, and copy link.
 */
public class CalculatorPage extends BasePage implements LocatorsCalculatorPage, InputFields{

    public static String ESTIMATED_SUMMARY = "default text to send email";
    
    @FindBy(css = SELECTED_PRODUCT_TITLE)
    private WebElement selectedProductTitle;

    @FindBy(className = ADD_TO_ESTIMATE_BUTTON)
    private WebElement addToEstimateButton;

    @FindBy(css = ADD_COMPUTE_ENGINE_BUTTON)
    private WebElement addComputeEngineButton;

    @FindBy(id = NUM_OF_INSTANCES_FIELD)
    private WebElement numOfInstancesField;

    @FindBy(xpath = OS_SOFTWARE_LISTBOX)
    private WebElement osSoftwareListBox;

    @FindBy(css = OS_SOFTWARE_OPTION)
    private WebElement osSoftwareOption;

    @FindBy(xpath = VM_CLASS_BUTTON)
    private WebElement vmClassButton;

    @FindBy(xpath = MACHINE_SERIES_LISTBOX)
    private WebElement machineSeriesLsitbox;

    @FindBy(xpath = N1_SERIES_LISTBOX_OPTION)
    private WebElement n1SeriesListboxOption;

    @FindBy(xpath = MACHINE_TYPE_LISTBOX)
    private WebElement machineTypeListbox;

    @FindBy(xpath = N1_STANDARD_8_MACHINE_TYPE_LISTBOX_OPTION)
    private WebElement n1Standard8MachineTypeListboxOption;

    @FindBy(xpath = ADD_GPUS_SWITCH)
    private WebElement addGPUsSwitch;

    @FindBy(xpath = GPU_TYPE_LISTBOX)
    private WebElement gpuTypeListbox;

    @FindBy(xpath = GPU_TYPE_LISTBOX_OPTION)
    private WebElement gpuTypeListboxOption;

    @FindBy(xpath = SSD_LISTBOX)
    private WebElement ssdListbox;

    @FindBy(xpath = SSD_LISTBOX_OPTION)
    private WebElement ssdListboxOption;

    @FindBy(xpath = SHARE_ESTIMATE_BUTTON)
    private WebElement shareEstimateButton;

    @FindBy(xpath = COPY_LINK_BUTTON)
    private WebElement copyLinkButton;

    @FindBy(css = OPEN_ESTIMATE_SUMMARY_BUTTON)
    private WebElement openEstimateSummaryButton;

    /**
     * Initializes the page object with the provided WebDriver instance.
     * @param driver The WebDriver instance.
     */
    public CalculatorPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Clicks the "Add to estimate" button to add a new resource to the estimate.
     * @return The current CalculatorPage instance for method chaining.
     */
    public CalculatorPage clickAddToEstimate() {
        clickElement(addToEstimateButton);
        logger.info("'Add to estimate' button clicked");
        return this;
    }

    /**
     * Clicks the "Add Compute Engine" button to select Compute Engine as the resource type to estimate.
     * @return The current CalculatorPage instance for method chaining.
     */
    public CalculatorPage clickComputeEngine() {
        clickElement(addComputeEngineButton);
        logger.info("Compute Engine resource selected");
        return this;
    }

    /**
     * Fills the Compute Engine form with specified values.
     * @return The current CalculatorPage instance for method chaining.
     */
    public CalculatorPage fillComputeEngineForm() {
        numOfInstancesField.clear();
        inputString(numOfInstancesField, NUM_OF_INSTANCES);

        clickElement(machineSeriesLsitbox, n1SeriesListboxOption);
        clickElement(n1SeriesListboxOption);
        // clickListboxElement(machineTypeListbox,n1Standard8MachineTypeListboxOption);
        // clickElement(n1Standard8MachineTypeListboxOption);
        // clickElement(addGPUsSwitch);
        logger.info("Compute Engine form completed");
        return this;
    }

    /**
     * Opens the estimate summary in a new tab and returns the URL to copy the URL for sharing.
     * Updates the URLs.ESTIMATED_SUMMARY with the new URL to save it for later.
     * @return The URL of the estimate summary page.
     */
    public String copyLinkToSend() {

        clickElement(openEstimateSummaryButton);
        ESTIMATED_SUMMARY = switchToNewTabAndGetUrl();
        logger.warn("Webdriver has switched to a new page");
        return  ESTIMATED_SUMMARY;
    }

    /**
     * Returns the title of the selected product from the page.
     * @return The text of the selected product title element.
     */
    public String getSelectedProductTitle() {
        return selectedProductTitle.getText();
    }
}
