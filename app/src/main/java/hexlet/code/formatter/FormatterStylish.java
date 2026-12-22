package hexlet.code.formatter;

import hexlet.code.Diff;
import hexlet.code.DiffState;
import java.util.List;

public class FormatterStylish implements Formatter {
    public String format(List<Diff> diffs) {
        StringBuilder result = new StringBuilder();

        result.append("{\n");

        for (Diff diff : diffs) {
            var state = diff.getState();
            String key = diff.getKey();

            if (state == DiffState.UNCHANGED) {
                result.append("    ")
                        .append(key)
                        .append(": ")
                        .append(diff.getOldVal())
                        .append('\n');
            } else {
                if (state == DiffState.REMOVED || state == DiffState.MODIFIED) {
                    result.append("  - ")
                            .append(key)
                            .append(": ")
                            .append(diff.getOldVal())
                            .append('\n');
                }

                if (state == DiffState.ADDED || state == DiffState.MODIFIED) {
                    result.append("  + ")
                            .append(key)
                            .append(": ")
                            .append(diff.getNewVal())
                            .append('\n');
                }
            }
        }

        result.append("}");

        return result.toString();
    }
}
