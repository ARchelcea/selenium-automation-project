package utils;

import org.json.JSONObject;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Reader {

    public static JSONObject getCredentials(String userKey) {
        try {
            String path = "src/testdataCredentials/credentials.json"; 
            String content = new String(Files.readAllBytes(Paths.get(path)));
            JSONObject allUsers = new JSONObject(content);
            return allUsers.getJSONObject(userKey);
        } catch (Exception e) {
            throw new RuntimeException("Could not read credentials for user: " + userKey, e);
        }
    }
    
    public static JSONObject getCheckoutData(String key) {
        try {
            String path = "src/testdataCredentials/checkoutData.json";
            String content = new String(Files.readAllBytes(Paths.get(path)));
            JSONObject allData = new JSONObject(content);
            return allData.getJSONObject(key);
        } catch (Exception e) {
            throw new RuntimeException("Could not read checkout data for key: " + key, e);
        }
    }
}
