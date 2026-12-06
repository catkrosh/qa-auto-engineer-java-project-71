package hexlet.code;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;


import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeSet;

public class Differ {

    public static String formatJson(TreeSet<String> keys, Map<String, String> fileA, Map<String, String> fileB) {
        String out = "{\n";

        for(String key : keys) {
            var valA = fileA.get(key);
            var valB = fileB.get(key);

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

    public static String formatYaml(TreeSet<String> keys, Map<String, String> fileA, Map<String, String> fileB) {
        String out = "";

        for(String key : keys) {
            var valA = fileA.get(key);
            var valB = fileB.get(key);

            if (valA != null && valA.equals(valB)) {
                out += "  " + key + ": " + valA + "\n";
            } else {
                if (valA != null) {
                    out += "- " + key + ": " + valA + "\n";
                }

                if (valB != null) {
                    out += "+ " + key + ": " + valB + "\n";
                }
            }
        }

        return out;
    }

    public static String generate(Path path1, Path path2) throws JacksonException, IOException {
        var fileA = Parser.parse(path1);
        var fileB = Parser.parse(path2);

        TreeSet<String> keys = new TreeSet<String>();
        keys.addAll(fileA.keySet());
        keys.addAll(fileB.keySet());

        if(Parser.hasExtension(path1, "json")) {
            return formatJson(keys, fileA, fileB);
        } else if(Parser.hasExtension(path1, "yml")) {
            return formatYaml(keys, fileA, fileB);
        }

        throw new RuntimeException("Unknown file format");
    }
}
