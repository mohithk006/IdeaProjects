package FileHandling;

import java.io.FileReader;
import java.io.IOException;

public class FileRead {

    static void main() {
        // try with resources
        try (FileReader inpSt = new FileReader("resources/data-read.txt")) {
            int letters = inpSt.read();
            while(inpSt.ready()) {
                System.out.println((char) letters);
                letters = inpSt.read();

            }

            System.out.println();
        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}