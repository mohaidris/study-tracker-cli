import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskStore {
    private final Path filePath;

    public TaskStore(Path filePath) { this.filePath = filePath; }

    public List<Task> load() throws IOException {
        List<Task> tasks = new ArrayList<>();
        if (!Files.exists(filePath)) return tasks;
        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) tasks.add(Task.fromRecord(line));
            }
        }
        return tasks;
    }

    public void save(List<Task> tasks) throws IOException {
        if (filePath.getParent() != null) Files.createDirectories(filePath.getParent());
        List<String> lines = new ArrayList<>();
        for (Task task : tasks) lines.add(task.toRecord());
        Files.write(filePath, lines, StandardCharsets.UTF_8);
    }

    public int nextId(List<Task> tasks) {
        int max = 0;
        for (Task task : tasks) if (task.getId() > max) max = task.getId();
        return max + 1;
    }
}
