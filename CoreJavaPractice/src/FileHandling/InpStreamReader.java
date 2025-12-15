package FileHandling;

import java.io.IOException;
import java.io.InputStreamReader;

public class InpStreamReader {

    static void main() throws IOException {
        // try with resources
        try (InputStreamReader inpSt = new InputStreamReader(System.in)) {
            System.out.println("Enter something: ");
            int leters = inpSt.read();
            while(inpSt.ready()) {
                System.out.println((char) leters);
            }

            System.out.println();
        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
