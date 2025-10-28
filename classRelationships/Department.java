package classRelationships;

public class Department {
    private String deptName;  // Nama yang dimiliki departemen
    private Manager manager;  // Objek yang dimiliki Manager (aggregation)

    // Konstruktor untuk menginisialisasi nama departemen
    public Department(String deptName) {
        this.deptName = deptName;
    }

    // Setter untuk menetapkan Manager pada departemen
    public void setManager(Manager manager) {
        this.manager = manager;
    }

    // Method dalam mendapatkan nama Manager departemen
    public String getManagerName() {
        if (manager != null) {
            return manager.getName();
        } else {
            return "Belum ada manager";
        }
    }
}