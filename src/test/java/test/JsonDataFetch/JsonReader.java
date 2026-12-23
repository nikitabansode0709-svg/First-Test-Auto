package test.JsonDataFetch;
import com.fasterxml.jackson.databind.ObjectMapper;
import test.JsonDataFetch.LoginData;
import java.io.File;
import java.io.IOException;

    public class JsonReader {
        public static LoginData getLoginData(String filePath) {
            ObjectMapper mapper = new ObjectMapper();
            try {
                // Parses JSON file directly into the Java Object
                return mapper.readValue(new File("src/test/java/test/JsonDataFetch/JsonReader.java"), LoginData.class);
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Failed to read JSON file at: " + filePath);
            }
        }
    }


