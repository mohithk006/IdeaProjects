package FileHandling;

import java.io.IOException;
import java.io.OutputStreamWriter;

public class OutpStreamWriter {
    static void main() throws IOException {
        try (OutputStreamWriter os = new OutputStreamWriter(System.out)) {
            os.write("Hello Java");
            os.write('2');
            os.write("324.234");
            os.write('M');
            char[] chAr = "Hey".toCharArray();
            os.write(chAr);
        }
    }
}
