import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TaskStore store = new TaskStore(Path.of("data", "tasks.txt"));
        try {
            List<Task> tasks = store.load();
            if (args.length == 0) { printUsage(); return; }
            switch (args[0]) {
                case "add" -> {
                    if (args.length < 4) { System.err.println("Usage: add <course> <minutes> <title>"); System.exit(1); }
                    String course = args[1];
                    int minutes = Integer.parseInt(args[2]);
                    String title = String.join(" ", Arrays.copyOfRange(args, 3, args.length));
                    Task task = new Task(store.nextId(tasks), title, course, minutes, false);
                    tasks.add(task);
                    store.save(tasks);
                    System.out.println("Added: " + task);
                }
                case "list" -> {
                    boolean onlyTodo = args.length >= 2 && args[1].equals("--todo");
                    for (Task task : tasks) if (!onlyTodo || !task.isCompleted()) System.out.println(task);
                }
                case "done" -> {
                    if (args.length < 2) { System.err.println("Usage: done <id>"); System.exit(1); }
                    int id = Integer.parseInt(args[1]);
                    boolean found = false;
                    for (Task task : tasks) { if (task.getId() == id) { task.markCompleted(); found = true; break; } }
                    if (!found) { System.err.println("Task not found: #" + id); System.exit(1); }
                    store.save(tasks);
                    System.out.println("Completed task #" + id);
                }
                case "summary" -> {
                    int totalMinutes = 0, doneMinutes = 0, doneCount = 0;
                    for (Task task : tasks) { totalMinutes += task.getMinutes(); if (task.isCompleted()) { doneCount++; doneMinutes += task.getMinutes(); } }
                    System.out.printf("Tasks completed : %d / %d%n", doneCount, tasks.size());
                    System.out.printf("Study logged    : %d / %d minutes%n", doneMinutes, totalMinutes);
                }
                default -> { System.err.println("Unknown command: " + args[0]); printUsage(); System.exit(1); }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }
    private static void printUsage() {
        System.out.println("Commands: add <course> <minutes> <title> | list [--todo] | done <id> | summary");
    }
}

