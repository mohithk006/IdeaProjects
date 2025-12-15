package FileHandling;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DirectoryScan {
    static void main() throws IOException {
//        Files.list(Paths.get(".")).forEach(System.out::println);
        Files.walk(Paths.get("."), 100).forEach(System.out::println);
    }

}
