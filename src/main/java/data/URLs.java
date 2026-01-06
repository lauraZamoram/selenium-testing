package data;

import utils.TestDataReader;

/**
 * Utility class containing URL constants used throughout the application.
 * These URLs are retrieved from test data properties based on the environment.
 */
public class URLs {
    /** URL for the price calculator page. */
    public static final String PRICE_CALCULATOR_URL = TestDataReader.getTestData("testdata.url.pricecalculator");

    /** URL for the search results page. */
    public static final String SEARCH_RESULTS_URL = TestDataReader.getTestData("testdata.url.searchresults");

    /** URL for the GCP home page. */
    public static final String GCP_HOME_URL = TestDataReader.getTestData("testdata.url.gcp");

    /** URL for the YOPmail service. */
    public static final String YOPMAIL = TestDataReader.getTestData("testdata.url.yopmail");

    /** URL for the YOPmail user page. */
    public static final String YOPMAIL_USER = TestDataReader.getTestData("testdata.url.yopmail.user");

    /** Default text to send in email for estimated summary. */
    public static String ESTIMATED_SUMMARY = "default text to send email";
}
