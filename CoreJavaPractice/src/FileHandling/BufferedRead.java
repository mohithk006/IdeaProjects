package FileHandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BufferedRead {
    static void main() {
        try (BufferedReader br = new BufferedReader(new FileReader("notes.txt"))) {
            while (br.ready()) {
                System.out.println(br.readLine());
            }
        } catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }
}