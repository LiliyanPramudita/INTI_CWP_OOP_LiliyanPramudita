package classRelationships;

public class Task {
    private String taskName; // Nama tugas

    // Konstruktor untuk menginisialisasi nama tugas
    public Task(String taskName) {
        this.taskName = taskName;
    }

    // Method untuk mendapatkan nama tugas
    public String getTaskName() {
        return taskName;
    }
}