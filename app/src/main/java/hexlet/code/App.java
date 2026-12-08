package hexlet.code;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.util.concurrent.Callable;
import java.nio.file.Path;

@Command(name = "app", mixinStandardHelpOptions = true, version = "app 1.0",
        description = "")
class AppCli implements Callable<Integer> {

    @Parameters(index = "0", description = "path to first file.")
    private String filepath1;
    @Parameters(index = "1", description = "path to second file.")
    private String filepath2;

    @Option(names = {"-f", "--format"}, description = "output format [default: stylish]")
    private String format = "stylish";

    @Override
    public Integer call() throws Exception { // your business logic goes here...
        Path path1 = FileSystems.getDefault().getPath(filepath1);
        Path path2 = FileSystems.getDefault().getPath(filepath2);

        //System.out.println(path1.toString());
        //System.out.println(path2.toString());

        if(!java.nio.file.Files.exists(path1)) {
            System.out.println(path1.toString() + " does not exist.");
            return -1;
        }

        if(!java.nio.file.Files.exists(path2)) {
            System.out.println(path2.toString() + " does not exist.");
            return -1;
        }

        System.out.println(Differ.generate(path1.toString(), path2.toString(), format));

        return 0;
    }

}

public class App {public static void main(String[] args) {
    int exitCode = new CommandLine(new AppCli()).execute(args);
    System.exit(exitCode);
}
}
