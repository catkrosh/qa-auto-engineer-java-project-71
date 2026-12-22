package hexlet.code.formatter;

import hexlet.code.Diff;
import java.util.Collection;
import java.util.List;
import java.util.Map;

public class FormatterPlain implements Formatter {
    private static String formatValue(Object value) {
        if (value == null) {
            return "null";
        } else if (value instanceof String) {
            return "'" + value + "'";
        } else if (value instanceof Collection<?> || value instanceof Map<?, ?>) {
            return "[complex value]";
        } else {
            return value.toString();
        }
    }

    public String format(List<Diff> diffs) {
        StringBuilder result = new StringBuilder();

        for (Diff diff : diffs) {
            var state = diff.getState();

            switch (state) {
                case MODIFIED:
                    result.append("Property '")
                            .append(diff.getKey())
                            .append("' was updated. From ")
                            .append(formatValue(diff.getOldVal()))
                            .append(" to ")
                            .append(formatValue(diff.getNewVal()));
                    break;
                case ADDED:
                    result.append("Property '")
                            .append(diff.getKey())
                            .append("' was added with value: ")
                            .append(formatValue(diff.getNewVal()));
                    break;
                case REMOVED:
                    result.append("Property '").append(diff.getKey()).append("' was removed");
                    break;
                case UNCHANGED:
                    continue;
            }

            if (diff != diffs.getLast()) result.append("\n");
        }

        return result.toString();
    }
}
