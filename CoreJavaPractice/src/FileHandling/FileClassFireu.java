package FileHandling;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;

public class FileClassFireu {
    static void main() throws IOException {

        // Creating the file
        File f = new File("n.txt");
        f.createNewFile();

        // Write in a file
        try (FileWriter fw = new FileWriter("notes.txt")){
            fw.write("こんにちは、世界！");
            fw.write("안녕하세요, 세상! ");
            fw.write("Kumusta ka, kalibutan!");
        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
