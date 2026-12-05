package hexlet.code;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.JacksonException;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Differ {
    public static Map<String, String> getData(String content) throws JacksonException {
        ObjectMapper objectMapper = new ObjectMapper();

        return objectMapper.readValue(content, new TypeReference<Map<String, String>>() {});
    }


    public static String generate(Path path1, Path path2) throws JacksonException, IOException {
        var jsonA = getData(java.nio.file.Files.readString(path1));
        var jsonB = getData(java.nio.file.Files.readString(path2));

        return "";
    }
}
