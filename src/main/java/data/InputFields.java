package data;

import utils.TestDataReader;

public interface InputFields {
    public static final String SEARCH_CALCULATOR_TEXT = TestDataReader.getTestData("testdata.input.calculator");
    public static final String NUM_OF_INSTANCES = TestDataReader.getTestData("testdata.input.instances");
    public static final String SENDER_EMAIL = TestDataReader.getTestData("testdata.input.sender");
    public static final String RECIPIENT_EMAIL = TestDataReader.getTestData("testdata.input.receiver");
    public static final String SUBJECT = TestDataReader.getTestData("testdata.input.subject");
    public static final String MARKETPLACE_TEXT = TestDataReader.getTestData("testdata.input.marketplace");
    
}
