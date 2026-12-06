package hexlet.code;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.JacksonException;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class Differ {
    public static Map<String, String> getData(String content) throws JacksonException {
        ObjectMapper objectMapper = new ObjectMapper();

        return objectMapper.readValue(content, new TypeReference<Map<String, String>>() {});
    }


    public static String generate(Path path1, Path path2) throws JacksonException, IOException {
        var jsonA = getData(java.nio.file.Files.readString(path1));
        var jsonB = getData(java.nio.file.Files.readString(path2));

        TreeSet<String> keys = new TreeSet<String>();
        keys.addAll(jsonA.keySet());
        keys.addAll(jsonB.keySet());

        String out = "{\n";

        for(String key : keys) {
            var valA = jsonA.get(key);
            var valB = jsonB.get(key);

            if (valA != null && valA.equals(valB)) {
                out += "  " + key + " : " + valA + "\n";
            } else {
                if (valA != null) {
                    out += "- " + key + " : " + valA + "\n";
                }

                if (valB != null) {
                    out += "+ " + key + " : " + valB + "\n";
                }
            }
        }

        out += "}";

        return out;
    }
}
