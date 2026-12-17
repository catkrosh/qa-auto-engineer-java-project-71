package hexlet.code.Formatter;

import com.fasterxml.jackson.core.JsonProcessingException;
import hexlet.code.Diff;
import java.util.List;

public interface Formatter {
    public String format(List<Diff> diffs) throws JsonProcessingException;
}
