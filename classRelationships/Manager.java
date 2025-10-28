package classRelationships;

public class Manager extends Person {
    private Task task; // Komposisi = Manager memiliki Task

    // Konstruktor Manager memanggil konstruktor Person
    public Manager(String name) {
        super(name);
    }

    // Setter untuk menambahkan Task ke Manager (komposisi)
    public void setTask(Task task) {
        this.task = task;
    }

    // Method untuk mendapatkan nama Task yang dimiliki Manager
    public String getTaskName() {
        if (task != null) {
            return task.getTaskName();
        } else {
            return "Tidak ada tugas";
        }
    }
}