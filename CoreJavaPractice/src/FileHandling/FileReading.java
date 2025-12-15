package FileHandling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class FileReading {
    static void main() throws IOException {
        Path filePath = Paths.get("notes.txt");

//        List<String> ls = Files.readAllLines(filePath);

        Files.lines(filePath).forEach(System.out::println);

    }
}
