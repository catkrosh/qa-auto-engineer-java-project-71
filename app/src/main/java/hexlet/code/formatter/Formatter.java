package hexlet.code.formatter;

import hexlet.code.Diff;
import java.io.IOException;
import java.util.List;

public interface Formatter {
    public String format(List<Diff> diffs) throws IOException;
}
