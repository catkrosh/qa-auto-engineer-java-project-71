import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import hexlet.code.Differ;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static org.junit.jupiter.api.Assertions.*;

public class DifferTest {

    @Test
    public void testGenerate() throws URISyntaxException, IOException {
        Path notAFile = Paths.get("no/such.file");
        assertThrows(IOException.class, () -> Differ.generate(notAFile, notAFile));
    }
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
    public void testGenerateJson() throws URISyntaxException, IOException {
        Path file1 = Paths.get(getClass().getClassLoader().getResource("file1.json").toURI());
        Path file2 = Paths.get(getClass().getClassLoader().getResource("file2.json").toURI());

        Path notAJson = Paths.get(getClass().getClassLoader().getResource("file3.json").toURI());

        Path notAFile = Paths.get("no/such.file");

        var out = Differ.generate(file1, file2);
        assertEquals(out, correct);

        out = Differ.generate(file1, file1);
        assertEquals(out, correct2);

        assertThrows(JacksonException.class, () -> Differ.generate(file1, notAJson));

        assertThrows(IOException.class, () -> Differ.generate(file1, notAFile));
    }

    private String correctYaml = "- follow: false\n" +
            "  host: hexlet.io\n" +
            "- proxy: 123.234.53.22\n" +
            "- timeout: 50\n" +
            "+ timeout: 20\n" +
            "+ verbose: true\n";

    private String correctYaml2 = "  follow: false\n" +
            "  host: hexlet.io\n" +
            "  proxy: 123.234.53.22\n" +
            "  timeout: 50\n";

    @Test
    public void testGenerateYaml() throws URISyntaxException, IOException {
        Path file1 = Paths.get(getClass().getClassLoader().getResource("file1.yml").toURI());
        Path file2 = Paths.get(getClass().getClassLoader().getResource("file2.yml").toURI());

        Path notAYaml = Paths.get(getClass().getClassLoader().getResource("file3.yml").toURI());


        var out = Differ.generate(file1, file2);
        assertEquals(out, correctYaml);

        out = Differ.generate(file1, file1);
        assertEquals(out, correctYaml2);

        assertThrows(MismatchedInputException.class, () -> Differ.generate(file1, notAYaml));

    }


}
