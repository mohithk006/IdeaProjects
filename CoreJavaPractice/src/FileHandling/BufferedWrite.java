package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWrite {
    static void main() {
//        try (BufferedWriter bw = new BufferedWriter(new FileWriter("resources/data-read.txt", true))) {
//            bw.write("hello there, this line is through BufferedWriter");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }

        String a= "a";
        String b = a.intern();

        System.out.println(a.equals(b));

    }
}
