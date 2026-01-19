import java.nio.file.*;
import static java.nio.file.StandardWatchEventKinds.*;

public class Ex11Watcher {
    public static void main(String[] args) throws Exception {
        WatchService watchService = FileSystems.getDefault().newWatchService();
        Path dir = Path.of(".");
        dir.register(watchService, ENTRY_CREATE, ENTRY_DELETE, ENTRY_MODIFY);

        System.out.println("Surveillance du dossier en cours...");
        WatchKey key;
        while ((key = watchService.take()) != null) {
            for (WatchEvent<?> event : key.pollEvents()) {
                System.out.println("Événement : " + event.kind() + " → " + event.context());
            }
            key.reset();
        }
    }

}
