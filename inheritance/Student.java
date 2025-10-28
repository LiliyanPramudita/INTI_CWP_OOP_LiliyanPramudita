package inheritance;

public class Student extends Person {
    //   Atribut tambahan untuk Student  
    private String studentId; // ID mahasiswa

    //   Konstruktor  
    // Memanggil konstruktor superclass (Person) dengan keyword 'super'
    public Student(String name, int age, String studentId) {
        super(name, age); // memanggil konstruktor Person
        this.studentId = studentId;
    }

    //   Getter tambahan untuk atribut subclass  
    public String getStudentId() {
        return studentId;
    }

    //   (Opsional) Method baru khusus Student  
    public String getStudentInfo() {
        return getInfo() + " - Student ID: " + studentId;
    }
}