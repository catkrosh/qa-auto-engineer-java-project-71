import com.fasterxml.jackson.core.JacksonException;
import hexlet.code.Differ;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class DifferTest {
    private String correct = "{\n" +
            "- follow : false\n" +
            "  host : hexlet.io\n" +
            "- proxy : 123.234.53.22\n" +
            "- timeout : 50\n" +
            "+ timeout : 20\n" +
            "+ verbose : true\n" +
            "}";

    private String correct2 = "{\n" +
            "  follow : false\n" +
            "  host : hexlet.io\n" +
            "  proxy : 123.234.53.22\n" +
            "  timeout : 50\n" +
            "}";

    @Test
    public void testGenerate() throws URISyntaxException, IOException {
        Path file1 = Paths.get(getClass().getClassLoader().getResource("file1.json").toURI());
        Path file2 = Paths.get(getClass().getClassLoader().getResource("file2.json").toURI());

        Path notAJson = Paths.get(getClass().getClassLoader().getResource("file3.txt").toURI());

        Path notAFile = Paths.get("no/such.file");

        var out = Differ.generate(file1, file2);
        assertEquals(out, correct);

        out = Differ.generate(file1, file1);
        assertEquals(out, correct2);

        assertThrows(JacksonException.class, () -> Differ.generate(file1, notAJson));

        assertThrows(IOException.class, () -> Differ.generate(file1, notAFile));
    }
}
