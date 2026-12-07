package level3;

public class Task {

    private int id;
    private String title;
    private String description;
    private String status;

    public Task(int id, String title, String description, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void markCompleted() {
        this.status = "Completed";
    }

    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Status: " + status;
    }

    public String toFileLine() {
        return id + "|" + title + "|" + description + "|" + status;
    }
}
