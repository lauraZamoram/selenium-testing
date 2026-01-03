package utils;
import java.util.ResourceBundle;

/**
 * Utility class for reading test data from properties files based on the environment.
 * Defaults to "qa" environment if not specified.
 */
public class TestDataReader {
    private static ResourceBundle resourceBundle = ResourceBundle.getBundle(System.getProperty("environment","qa"));

    /**
     * Retrieves the test data value for the specified key from the resource bundle.
     *
     * @param key the key whose associated value is to be returned
     * @return the string value associated with the key
     */
    public static String getTestData(String key){
        return resourceBundle.getString(key);
    }
}
