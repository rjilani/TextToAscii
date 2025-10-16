import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {

        System.out.println("Hello, World!");

        String s = Files.readString(Path.of("C:\\Users\\rjilani\\Documents\\IdeaProjects\\TextToascci\\test.txt"));


        byte[] bytes = s.getBytes("US-ASCII");

        String filePath = "C:\\Users\\rjilani\\Documents\\IdeaProjects\\TextToascci\\testsss.bin";

        try (ByteArrayOutputStream fos = new ByteArrayOutputStream ()) {

            for (byte b: bytes) {
                System.out.println((char)b);
                System.out.println(b);
                fos.write((int)b);
                if (b == 10) {
                    System.out.println("this is new line");
                }
            }

            byte[] result = fos.toByteArray();
            System.out.println(fos);
            System.out.println("Byte array successfully written to " + filePath);
        } catch (IOException e) {
            System.err.println("Error writing byte array to file: " + e.getMessage());
            e.printStackTrace();
        }


    }
}