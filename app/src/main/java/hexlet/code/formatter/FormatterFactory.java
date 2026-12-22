package hexlet.code.formatter;

public class FormatterFactory {
    public static Formatter makeFormatter(String format) {
        return switch (format) {
            case "plain" -> new FormatterPlain();
            case "stylish" -> new FormatterStylish();
            case "json" -> new FormatterJson();
            default -> throw new RuntimeException("Unsupported format \"" + format + "\"");
        };
    }
}
