package FileHandling;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class FileWriting {
    static void main() throws IOException {

        Path filePath = Paths.get("resources/data-read.txt");
        FileReader fs = new FileReader("resources/data-read.txt");
        int data;
//        while((data = fs.read()) != -1) System.out.print(STR."\{data} ");

        List<String> ls = new ArrayList<>(List.of("hello", "a new line written to the file", "hello y'all"));

        Files.write(filePath, ls);
    }
}
