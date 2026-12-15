import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class NoteLogger {
    public static void appendLine(Path file, String line) throws IOException {
        Path normalizedFile = file.normalize();
        if (normalizedFile.getParent() != null) {
            Files.createDirectories(normalizedFile.getParent());
        }
        Files.writeString(normalizedFile, line + System.lineSeparator(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static List<String> readAll(Path file) throws IOException {
        try {
            return Files.readAllLines(file.normalize(), StandardCharsets.UTF_8);
        } catch(NoSuchFileException e) {
            return List.of();
        }
    }

    public static void main(String[] args) throws IOException {
        Path log = Path.of("hw_notes", "diary.txt");
        Files.deleteIfExists(log); // очищаем перед запуском, чтобы результат был воспроизводимым
        appendLine(log, "Первая запись");
        appendLine(log, "Вторая запись");
        System.out.println(readAll(log)); // Ожидаем: [Первая запись, Вторая запись]
    }
}
