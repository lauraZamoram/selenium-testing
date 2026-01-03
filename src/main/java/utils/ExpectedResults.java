package utils;

/**
 * Enum containing expected result strings used in tests.
 * Provides predefined constants for various expected outcomes in the application.
 */
public enum ExpectedResults {
    COMPUTE_ENGINE_TITLE ("Compute Engine"),
    EESTIMATE_PREVIEW_LINK ("https://cloud.google.com/products/calculator/estimate-preview/"),
    MESSAGE_AFTER_SENT_EMAIL("Your message has been sent");

    private String expectedResult;

    /**
     * Constructor for ExpectedResults enum.
     * Initializes the enum constant with the expected result string.
     *
     * @param expectedResult The string value associated with the enum constant.
     */
    ExpectedResults(String expectedResult){
        this.expectedResult = expectedResult;
    }

    /**
     * Retrieves the expected result string for this enum constant.
     *
     * @return The expected result string.
     */
    public String getExpectedResult(){
        return expectedResult;
    }

    
}
