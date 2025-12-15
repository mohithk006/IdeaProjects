package FileIO;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class RevFiles {
    public static void main(String[] args) throws IOException {
        File file = new File("outp.txt");
        boolean created = file.createNewFile();

       try(BufferedWriter w = new BufferedWriter(new FileWriter(file))) {

       } catch (IOException e) {
           throw new IOException(e);
       }
    }   
}
