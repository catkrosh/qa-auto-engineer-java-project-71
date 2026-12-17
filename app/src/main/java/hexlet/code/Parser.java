package hexlet.code;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import java.io.IOException;
import java.util.Map;

public class Parser {

    public static Map<String, Object> parse(String content, String type) throws IOException {
        ObjectMapper objectMapper;

        if (type.equals("json")) {
            objectMapper = new ObjectMapper();
        } else if (type.contains("yml") || type.contains("yaml")) {
            objectMapper = new YAMLMapper();
        } else {
            throw new IOException("wrong file type");
        }

        return objectMapper.readValue(content, new TypeReference<Map<String, Object>>() {});
    }
}
