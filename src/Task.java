public class Task {
    private final int id;
    private final String title;
    private final String course;
    private final int minutes;
    private boolean completed;

    public Task(int id, String title, String course, int minutes, boolean completed) {
        this.id = id;
        this.title = title;
        this.course = course;
        this.minutes = minutes;
        this.completed = completed;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCourse() { return course; }
    public int getMinutes() { return minutes; }
    public boolean isCompleted() { return completed; }
    public void markCompleted() { this.completed = true; }

    public String toRecord() {
        return id + "|" + completed + "|" + minutes + "|" + course.replace("|", "/") + "|" + title.replace("|", "/");
    }

    public static Task fromRecord(String line) {
        String[] parts = line.split("\\|", 5);
        if (parts.length < 5) throw new IllegalArgumentException("Malformed task record: " + line);
        return new Task(Integer.parseInt(parts[0].trim()), parts[4].trim(), parts[3].trim(), Integer.parseInt(parts[2].trim()), Boolean.parseBoolean(parts[1].trim()));
    }

    @Override
    public String toString() {
        String status = completed ? "[DONE]" : "[TODO]";
        return String.format("#%d %s (%s, %d min) - %s", id, status, course, minutes, title);
    }
}
