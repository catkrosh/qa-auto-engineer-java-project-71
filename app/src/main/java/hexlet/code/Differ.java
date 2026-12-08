package hexlet.code;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;


import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeSet;

public class Differ {

    public static String generate(Path path1, Path path2, String format) throws JacksonException, IOException {
        var fileA = Parser.parse(path1);
        var fileB = Parser.parse(path2);


        var diffs = Diff.prepare(fileA, fileB);

        if(format.equals("stylish")) {
            return Formatter.formatStylish(diffs);
        } else if(format.equals("plain")) {
            return Formatter.formatPlain(diffs);
        } else if(format.equals("json")) {
            return Formatter.formatJson(diffs);
        }

        throw new RuntimeException("Unknown file format");
    }

    public static String generate(Path path1, Path path2) throws JacksonException, IOException {
        return generate(path1, path2, "stylish");
    }

    public static String generate(String path1, String path2, String format) throws JacksonException, IOException {
        return generate(FileSystems.getDefault().getPath(path1),
                        FileSystems.getDefault().getPath(path2), format);
    }

    public static String generate(String path1, String path2) throws JacksonException, IOException {
        return generate(path1, path2, "stylish");
    }
}
