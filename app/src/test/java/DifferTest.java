import com.fasterxml.jackson.core.JacksonException;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import hexlet.code.Differ;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class DifferTest {

    private static Path getFixture(String name) throws IOException, URISyntaxException {
        return Paths.get(Objects.requireNonNull(DifferTest.class.getClassLoader().getResource(name)).toURI());
    }

    private static String readFixture(String name) throws IOException, URISyntaxException {
        return Files.readString(getFixture(name));
    }

    @Test
    public void testGenerate() throws URISyntaxException, IOException {
        Path notAFile = Paths.get("no/such.file.json");
        assertThrows(IOException.class, () -> Differ.generate(notAFile, notAFile, "stylish"));
    }

    @Test
    public void testGenerateJson() throws URISyntaxException, IOException {
        Path file1 = getFixture("file1.json");
        Path file2 = getFixture("file2.json");

        String correct = readFixture("diff1.txt");
        String correct2 = readFixture("diff2.txt");
        String correct3 = readFixture("diff3.txt");
        String correct4 = readFixture("diff4.json");
        String correct5 = readFixture("diff5.json");

        Path notAJson = Paths.get(getClass().getClassLoader().getResource("file3.json").toURI());

        Path notAFile = Paths.get("no/such.file");

        var out = Differ.generate(file1, file2, "stylish");
        assertEquals(correct, out);

        out = Differ.generate(file1, file1, "stylish");
        assertEquals(correct2, out);

        assertThrows(JacksonException.class, () -> Differ.generate(file1, notAJson, "stylish"));

        assertThrows(IOException.class, () -> Differ.generate(file1, notAFile, "stylish"));

        out = Differ.generate(file1, file2, "plain");
        assertEquals(correct3, out);

        out = Differ.generate(file1, file2, "json");
        assertEquals(correct4, out);

        out = Differ.generate(file1, file1, "json");
        assertEquals(correct5, out);
    }

    @Test
    public void testGenerateYaml() throws URISyntaxException, IOException {
        Path file1 = getFixture("file1.yml");
        Path file2 = getFixture("file2.yml");

        String correct = readFixture("diff1.txt");
        String correct2 = readFixture("diff2.txt");
        String correct3 = readFixture("diff3.txt");
        String correct4 = readFixture("diff4.json");
        String correct5 = readFixture("diff5.json");

        Path notAYaml = Paths.get(getClass().getClassLoader().getResource("file3.yml").toURI());


        var out = Differ.generate(file1, file2, "stylish");
        assertEquals(correct, out);

        out = Differ.generate(file1, file1, "stylish");
        assertEquals(correct2, out);

        assertThrows(MismatchedInputException.class, () -> Differ.generate(file1, notAYaml, "stylish"));

        out = Differ.generate(file1, file2, "plain");
        assertEquals(correct3, out);

        out = Differ.generate(file1, file2, "json");
        assertEquals(correct4, out);

        out = Differ.generate(file1, file1, "json");
        assertEquals(correct5, out);
    }
}
