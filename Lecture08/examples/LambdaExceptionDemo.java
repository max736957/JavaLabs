import java.io.*;
interface FileAction {
    boolean processFile(BufferedReader reader) throws IOException;
}
public class LambdaExceptionDemo {
    public static void main(String[] args) throws IOException {
        FileAction fileReader = reader -> {
            int data = reader.read();
            return data != -1;
        };
        try (BufferedReader reader = new BufferedReader(new StringReader("Java"))) {
            System.out.println(fileReader.processFile(reader));
            reader.close();
            try {
                fileReader.processFile(reader);
            } catch (IOException e) {
                System.out.println("IOException: " + e.getMessage());
            }
        }
    }
}
