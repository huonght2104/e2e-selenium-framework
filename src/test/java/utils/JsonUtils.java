package utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;

public class JsonUtils {
    private static final String TESTDATA_PATH = "src/test/resources/testdata/users.json";

    public static JsonNode getUsers() {
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readTree(new File(TESTDATA_PATH));
        } catch (IOException e) {
            throw new RuntimeException("cannot read file users.json", e);
        }
    }
}

