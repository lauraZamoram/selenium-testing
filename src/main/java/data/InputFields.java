package data;

import utils.TestDataReader;

/**
 * Utility class containing input field constants used in Web Pages.
 * Provides predefined string values for various input fields retrieved from test data.
 */
public class InputFields {
    /** The search text for the calculator. */
    public static final String SEARCH_CALCULATOR_TEXT = TestDataReader.getTestData("testdata.input.calculator");
    /** The number of instances input. */
    public static final String NUM_OF_INSTANCES = TestDataReader.getTestData("testdata.input.instances");
    /** The sender email address. */
    public static final String SENDER_EMAIL = TestDataReader.getTestData("testdata.input.sender");
    /** The recipient email address. */
    public static final String RECIPIENT_EMAIL = TestDataReader.getTestData("testdata.input.receiver");
    /** The subject line for emails. */
    public static final String SUBJECT = TestDataReader.getTestData("testdata.input.subject");
    
    
}
