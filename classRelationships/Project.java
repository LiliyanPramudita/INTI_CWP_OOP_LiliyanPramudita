package classRelationships;


public class Project {
    private String projectName; // Nama proyek
    private Employee leader;    // Pemimpin proyek (asosiasi dengan Employee)

    // Konstruktor untuk mengatur nama proyek dan pemimpin
    public Project(String projectName, Employee leader) {
        this.projectName = projectName;
        this.leader = leader;
    }

    // Method untuk mendapatkan nama pemimpin proyek
    public String getLeaderName() {
        return leader.getName();
    }
}