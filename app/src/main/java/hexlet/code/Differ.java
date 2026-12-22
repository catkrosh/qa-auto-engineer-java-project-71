package hexlet.code;

import hexlet.code.formatter.FormatterFactory;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;

public class Differ {

    public static String getType(Path path) throws IOException {
        var string = path.toString();

        var extension = string.substring(string.lastIndexOf('.') + 1);

        if (extension.equals("json")) {
            return "json";
        } else if (extension.equals("yml") || extension.equals("yaml")) {
            return "yaml";
        } else {
            throw new IOException("Unknown extension for \"" + string + "\"");
        }
    }

    public static String generate(Path path1, Path path2, String format) throws IOException {
        var fileA =
                Parser.parse(Files.readString(path1.toAbsolutePath().normalize()), getType(path1));
        var fileB =
                Parser.parse(Files.readString(path2.toAbsolutePath().normalize()), getType(path2));

        var diffs = Diff.prepare(fileA, fileB);
        var formatter = FormatterFactory.makeFormatter(format);

        return formatter.format(diffs);
    }

    public static String generate(Path path1, Path path2) throws IOException {
        return generate(path1, path2, "stylish");
    }

    public static String generate(String path1, String path2, String format) throws IOException {
        return generate(
                FileSystems.getDefault().getPath(path1),
                FileSystems.getDefault().getPath(path2),
                format);
    }

    public static String generate(String path1, String path2) throws IOException {
        return generate(path1, path2, "stylish");
    }
}
