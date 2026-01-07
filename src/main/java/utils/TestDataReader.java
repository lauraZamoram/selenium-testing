package utils;
import java.util.ResourceBundle;

/**
 * Class for reading test data from properties files based on the environment specified.
 * Defaults to "qa" environment if not specified.
 */
public class TestDataReader {
    private static ResourceBundle resourceBundle = ResourceBundle.getBundle(System.getProperty("environment","qa"));

    /**
     * Returns the test data value for the specified key from the resource bundle.
     * @param key the key associated to the value that wants to return.
     * @return the string value associated with the key.
     */
    public static String getTestData(String key){
        return resourceBundle.getString(key);
    }
}
