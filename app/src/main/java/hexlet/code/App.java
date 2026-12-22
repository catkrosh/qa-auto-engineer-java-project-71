package hexlet.code;

import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

@Command(
        name = "app",
        mixinStandardHelpOptions = true,
        version = "app 1.0",
        description = "Compares two configuration files and shows a difference.")
public class App implements Callable<Integer> {

    @Parameters(index = "0", description = "path to first file.")
    private String filepath1;

    @Parameters(index = "1", description = "path to second file.")
    private String filepath2;

    @Option(
            names = {"-f", "--format"},
            description = "output format [default: stylish]",
            defaultValue = "stylish")
    private String format;

    @Override
    public Integer call() throws Exception {
        Path path1 = FileSystems.getDefault().getPath(filepath1);
        Path path2 = FileSystems.getDefault().getPath(filepath2);

        if (!java.nio.file.Files.exists(path1)) {
            System.out.println(path1.toString() + " does not exist.");
            return -1;
        }

        if (!java.nio.file.Files.exists(path2)) {
            System.out.println(path2.toString() + " does not exist.");
            return -1;
        }

        System.out.println(Differ.generate(path1, path2, format));

        return 0;
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new App()).execute(args);
        System.exit(exitCode);
    }
}
