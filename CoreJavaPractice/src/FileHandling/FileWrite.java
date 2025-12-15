package FileHandling;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileWrite {
    static void main() {
        try (FileWriter fw = new FileWriter("resources/data-read.txt", true)) {
            fw.write("Bro, Written this using FileWriter\n");
            fw.write("Hey this is a new line written using FileWriter\n");

            fw.write("the above will get appended again and again the moment you run this class main()\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
