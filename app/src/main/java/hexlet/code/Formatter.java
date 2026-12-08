package hexlet.code;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.awt.*;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeSet;

public class Formatter {

    public static String formatStylish(List<Diff> diffs) {
        StringBuilder result = new StringBuilder();

        result.append("{\n");

        for(Diff diff : diffs) {
            int state = diff.getState();
            String key = diff.getKey();

            if (state == Diff.unchanged ) {
                result.append("    ").append(key).append(": ").append(diff.getOldVal()).append('\n');
            } else {
                if (state == Diff.removed || state == Diff.modified) {
                    result.append("  - ").append(key).append(": ").append(diff.getOldVal()).append('\n');
                }

                if (state == Diff.added || state == Diff.modified) {
                    result.append("  + ").append(key).append(": ").append(diff.getNewVal()).append('\n');
                }
            }
        }

        result.append("}");

        return result.toString();
    }

    public static String formatVal(Object val) {
        if(val == null) {
            return "null";
        } else if (val instanceof String) {
            return "'" + val + "'";
        } else if (val instanceof Collection<?> || val instanceof Map<?,?>) {
            return "[complex value]";
        } else {
            return val.toString();
        }
    }

    public static String formatPlain(List<Diff> diffs) {
        StringBuilder result = new StringBuilder();
        String last = diffs.getLast();

        for(Diff diff : diffs) {

            if (diff.getState() == Diff.unchanged)
                continue;

            switch (diff.getState()) {
                case Diff.modified:
                    result.append("Property '").append(diff.getKey()).append("' was updated. From ")
                            .append(formatVal(diff.getOldVal())).append(" to ")
                            .append(formatVal(diff.getNewVal()));
                    break;
                case Diff.added:
                    result.append("Property '").append(diff.getKey()).append("' was added with value: ")
                            .append(formatVal(diff.getNewVal()));
                    break;
                case Diff.removed:
                    result.append("Property '").append(diff.getKey()).append("' was removed");
                    break;
            }

            if (diff != last)
                result.append("\n");
        }

        return result.toString();
    }

    public static String formatJson(List<Diff> diffs) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();
        return mapper.writeValueAsString(diffs);
    }
}
