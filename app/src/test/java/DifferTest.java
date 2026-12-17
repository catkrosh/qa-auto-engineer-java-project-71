import static org.junit.jupiter.api.Assertions.*;

import hexlet.code.Differ;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Objects;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class DifferTest {

    private static Path getFixture(String name) throws IOException, URISyntaxException {
        return Paths.get(
                Objects.requireNonNull(
                        DifferTest.class.getClassLoader().getResource(name).toURI()));
    }

    private static String readFixture(String name) throws IOException, URISyntaxException {
        return Files.readString(getFixture(name));
    }

    @ParameterizedTest
    @MethodSource({"jsonProvider", "yamlProvider"})
    void testGenerate(String missingName, String fileName1, String fileName2, String wrongName)
            throws IOException, URISyntaxException {
        var missingFile = Paths.get(missingName);
        var file1 = getFixture(fileName1);
        var file2 = getFixture(fileName2);
        var wrongFormat = getFixture(wrongName);

        String correct = readFixture("diff1.txt");
        String correct2 = readFixture("diff2.txt");
        String correct3 = readFixture("diff3.txt");
        String correct4 = readFixture("diff4.json");
        String correct5 = readFixture("diff5.json");

        assertThrows(IOException.class, () -> Differ.generate(missingFile, missingFile, "stylish"));
        assertThrows(IOException.class, () -> Differ.generate(file1, wrongFormat, "stylish"));

        var out = Differ.generate(file1, file2, "stylish");
        assertEquals(correct, out);

        out = Differ.generate(file1, file1, "stylish");
        assertEquals(correct2, out);

        out = Differ.generate(file1, file2, "plain");
        assertEquals(correct3, out);

        out = Differ.generate(file1, file2, "json");
        assertEquals(correct4, out);

        out = Differ.generate(file1, file1, "json");
        assertEquals(correct5, out);
    }

    static Stream<Arguments> jsonProvider() throws IOException, URISyntaxException {
        return Stream.of(
                Arguments.of("no/such.file.json", "file1.json", "file2.json", "file3.json"));
    }

    static Stream<Arguments> yamlProvider() throws IOException, URISyntaxException {
        return Stream.of(Arguments.of("no/such.file.yml", "file1.yml", "file2.yml", "file3.yml"));
    }
}
