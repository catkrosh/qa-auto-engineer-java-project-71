package hexlet.code;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

public class Parser {
    public static boolean hasExtension(Path path, String extension) {
        return path.toString().endsWith(extension);
    }

    public static Map<String, Object>  parse(Path path) throws IOException {
        ObjectMapper objectMapper;

        if (hasExtension(path, "json")) {
            objectMapper = new ObjectMapper();
        } else if (hasExtension(path, "yml")) {
            objectMapper = new YAMLMapper();
        } else {
            throw new IOException("wrong file type");
        }
        var content = Files.readString(path);
        return objectMapper.readValue(content, new TypeReference<Map<String, Object>>() {});
    }
}
