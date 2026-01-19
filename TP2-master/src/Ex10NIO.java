import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Ex10NIO {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("data.txt");
        Files.writeString(path, "Bonjour NIO.2 !");
        String contenu = Files.readString(path);
        System.out.println("Contenu : " + contenu);

    }
}
